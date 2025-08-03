package com.pass.AuthService.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.GeneratedValue;


@Data //combination of several annotations: @Getter, @Setter, @ToString, @EqualsAndHashCode, and @RequiredArgsConstructor.
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="user_")//giving detail of the table in this case to give custom name for table to prevent from confusion in database because using User will create error 
public class User {
	
   @Id
   @GeneratedValue //just generate value because it's default value is auto
   private Integer Id;
   private String Firstname;
   private String Middlename;
   private String Lastname;
   private String email;
   private String Password;
   private boolean emailverification;
   private String VerificationToken;
   
}
