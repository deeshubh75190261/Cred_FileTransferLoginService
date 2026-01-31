package com.credentek.fantailpm.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.credentek.fantailpm.Entity.FTP_USER_MST;

@Repository
public interface UserLoginRepository extends JpaRepository<FTP_USER_MST, String> {
	
	FTP_USER_MST findByUserCdAndUserPassword(String userCd, String userPassword);

	@Query("SELECT rm.menu.menuId, rm.menu.menuDesc, rm.menu.action " + "FROM FTP_USER_MST u " + "JOIN u.role r "
			+ "JOIN r.roleMenuMappings rm " + "WHERE u.userCd =:userCd")
	List<Object[]> findMenuDataByUserCd(@Param("userCd") String userCd);

	FTP_USER_MST findByUserCd(String userCd);

	Optional<FTP_USER_MST> findByEmail(String email);

	Optional<FTP_USER_MST> findByUserCdAndEmail(String userCd, String email);

	List<FTP_USER_MST> findByUserCdAndUserNameAndStatus(String userCd, String userName, String status);
	
	
	
//	FTP_USER_MST findByUserIdAndUserPassword(String userId, String userPassword);
//
////	@Query("SELECT rm.menu.menuId, rm.menu.menuDesc, rm.menu.action " + "FROM FTP_USER_MST u " 
////			+ "JOIN r.Com_Role_Menu_Mapping rm " + "WHERE u.userId =:userId")
////	List<Object[]> findMenuDataByUserId(@Param("userId") String userId);
//
//	FTP_USER_MST findByUserId(String userId);
//
//	Optional<FTP_USER_MST> findByemailID(String email);
//
//	Optional<FTP_USER_MST> findByUserIdAndEmailID(String userId, String email);
//
//	List<FTP_USER_MST> findByUserIdAndUserNameAndStatus(String userId, String userName, String status);		
}
