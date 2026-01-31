package com.credentek.fantailpm.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailpm.Entity.FTP_USER_MST;


@Repository
@Transactional
public class UserLoginDaoImpl {

	protected Logger log = LoggerFactory.getLogger(PendingFilesDaoImpl.class);
	
	@PersistenceContext
	EntityManager entityManager;

	
	public List<FTP_USER_MST> fetchByUserIdAndPassword()
	{
		
		Session session = null;
		Query query = null;
		List<FTP_USER_MST> lst = new ArrayList<FTP_USER_MST>();
		
		try 
		{
			session = entityManager.unwrap(Session.class);
			
			query = session.createQuery("from FTP_USER_MST");
//			query.setParameter("userId", userId);
//			query.setParameter("userPassword", userPassword);
			
			lst = query.getResultList();
			
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return lst;
	}
	
	public List<FTP_USER_MST> fetchByUserIdAndUserNameAndUserStatus(String userId,String userName,String userStatus)
	{
		
		Session session = null;
		Query query = null;
		List<FTP_USER_MST> lst = new ArrayList<FTP_USER_MST>();
		
		try 
		{
			session = entityManager.unwrap(Session.class);
			
			query = session.createQuery("from FTP_USER_MST where userId =:userId and userName=:userName");
			query.setParameter("userId", userId);
			query.setParameter("userName", userName);
			query.setParameter("userPassword", userStatus);
			
			lst = query.getResultList();
			
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return lst;
	}
	public List<FTP_USER_MST> fetchByUserIdAndEmailId(String userId, String emailID)
	{
		
		Session session = null;
		Query query = null;
		List<FTP_USER_MST> lst = new ArrayList<FTP_USER_MST>();
		
		try 
		{
			session = entityManager.unwrap(Session.class);
			
			query = session.createQuery("from FTP_USER_MST where userId =:userId and emailID=:emailID");
			query.setParameter("userId", userId);
			query.setParameter("emailID", emailID);
			
			lst = query.getResultList();
			
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return lst;
	}
	public List<FTP_USER_MST> fetchByEmailId(String emailID)
	{
		
		Session session = null;
		Query query = null;
		List<FTP_USER_MST> lst = new ArrayList<FTP_USER_MST>();
		
		try 
		{
			session = entityManager.unwrap(Session.class);
			
			query = session.createQuery("from FTP_USER_MST where emailID =:emailID");
			query.setParameter("emailID", emailID);
			lst = query.getResultList();
			
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return lst;
	}
	
	public List<FTP_USER_MST> fetchByUserId(String userId)
	{
		
		Session session = null;
		Query query = null;
		List<FTP_USER_MST> lst = new ArrayList<FTP_USER_MST>();
		
		try 
		{
			session = entityManager.unwrap(Session.class);
			
			query = session.createQuery("from FTP_USER_MST where userId =:userId");
			query.setParameter("userId", userId);
			
			lst = query.getResultList();
			
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
		return lst;
	}
	
	
	public void updateLogoutDate(String userId) 
	{
		Session session = null;
		Query query = null;
		int i=0;
		try 
		{
			session = entityManager.unwrap(Session.class);
			query=session.createQuery("update FTP_USER_MST set logoutDate=null where userCd=:userCd ");
			query.setParameter("userCd", userId);
			i = query.executeUpdate();
			log.info("Result : "+ i);
		}catch(Exception e) 
		{
			log.info("Exception : "+ e);
		}
	}
}
