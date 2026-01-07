package com.hkhs.hmms.util;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;

/**
 * ��ȡ���ݿ�����
 * 
 * @author john.gao
 * @version 1.0
 *
 */
public class DBConnection {

	/**
	 * get Connection
	 * 
	 * @return Connection
	 */
	public static Connection getConnection() {

		Connection connection = null;
		// Configuration Config = new Configuration("/jdbc.properties");
		Configuration Config = new Configuration("jdbc.properties"); //20260106
		// Config.initConfig("jdbc.properties");
		String jndi = Config.getValue("jdbc.jndi");

		String scope = Config.getValue("jdbc.scope");

		if (!DataUtil.isEmpty(jndi) && !"test".equals(scope)){
			
			try {
				/*
				 * Properties props = new Properties();
				 * props.put(Context.INITIAL_CONTEXT_FACTORY,
				 * "org.jboss.naming.remote.client.InitialContextFactory");
				 * props.put(Context.PROVIDER_URL, "remote://localhost:4447");
				 * //props.put(Context.SECURITY_PRINCIPAL, "admin");
				 * //props.put(Context.SECURITY_CREDENTIALS, "password");
				 */
				Context ctx = new InitialContext();
				Object datasourceRef = ctx.lookup(jndi);
				DataSource ds = (DataSource) datasourceRef;
				connection = ds.getConnection();
			} catch (Exception e) {
				System.out.println("open connection error");
				e.printStackTrace();
			}
			return connection;
		}
		System.out.println("-----Use jdbc for test------");
		String driverString = Config.getValue("jdbc.class");
		String dburl = Config.getValue("jdbc.url");
		String username = Config.getValue("jdbc.username");
		String password = Config.getValue("jdbc.password");

		// System.out.println(driverString);
		// System.out.println(dburl);
		// System.out.println(username);

		try {
			Class.forName(driverString);
			connection = DriverManager.getConnection(dburl, username, password);

		} catch (ClassNotFoundException e) {
			System.out.println("no driver class");
			e.printStackTrace();
		} catch (SQLException e) {
			System.out.println("open connection error");
			e.printStackTrace();
		}
		return connection;
	}

	public static void closeResultSet(ResultSet rs) {
		try {
			if (rs != null) {
				rs.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void closeProc(CallableStatement proc) {
		try {
			if (proc != null) {
				proc.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void closePreparedStatement(PreparedStatement psmt) {
		try {
			if (psmt != null) {
				psmt.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void closeConnection(Connection conn) {
		try {
			if (conn != null) {
				conn.close();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void beginTransaction(Connection conn) {
		try {
			if (conn != null) {
				conn.setAutoCommit(false);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void rollback(Connection conn) {
		try {
			if (conn != null) {
				conn.rollback();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void commit(Connection conn) {
		try {
			if (conn != null) {
				conn.commit();
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		Connection connection = DBConnection.getConnection();
		try {
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
