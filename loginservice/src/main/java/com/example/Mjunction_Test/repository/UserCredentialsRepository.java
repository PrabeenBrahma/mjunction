package com.example.Mjunction_Test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Mjunction_Test.entity.Menu;
import com.example.Mjunction_Test.entity.UserCredentials;

@Repository
public interface UserCredentialsRepository extends JpaRepository<UserCredentials,Integer> {
	
	@Query(value="select * from mjlocal.user_credentials u where u.usercode=? and u.userpassword=?;",nativeQuery=true)
	public UserCredentials findbyusercodeandpassword(String usercode,String userpassword);
	
	public List<UserCredentials> findAll();
	
	@Query(value="select * from mjlocal.user_credentials u where u.usercode=? ",nativeQuery=true)
	public UserCredentials findbyusercode(String username);

	@Modifying
    @Query("UPDATE UserCredentials u SET u.session_token = :sessionToken WHERE u.usercode = :usercode")
    public void updateSessionToken(@Param("sessionToken") String sessionToken, @Param("usercode") String usercode);
	

    



	

}
