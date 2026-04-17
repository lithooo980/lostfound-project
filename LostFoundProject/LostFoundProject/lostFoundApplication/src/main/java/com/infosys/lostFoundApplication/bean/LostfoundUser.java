package com.infosys.lostFoundApplication.bean;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "LOSTFOUND_USERS")
public class LostfoundUser implements UserDetails {
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "USERNAME", nullable = false, length = 100)
	private String username;
	@Column(name = "PASSWORD", nullable = false, length = 255)
	private String password;
	@Column(name = "PERSONAL_NAME", nullable = false, length = 150)
	private String personalName;
	@Column(name = "EMAIL", nullable = false, length = 200)
	private String email;
	@Column(name = "ROLE", nullable = false, length = 50)
	private String role;
	
	public LostfoundUser() {
	}
 
	public LostfoundUser(String username, String password, String personalName, String email, String role) {
		this.username = username;
		this.password = password;
		this.personalName = personalName;
		this.email = email;
		this.role = role;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getUsername() {
		return username;
	}
	
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getPersonalName() {
		return personalName;
	}
	public void setPersonalName(String personalName) {
		this.personalName = personalName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	@JsonIgnore
	@Transient
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority(role));
	}

	@Override
	@JsonIgnore
	@Transient
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	@JsonIgnore
	@Transient
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	@JsonIgnore
	@Transient
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	@JsonIgnore
	@Transient
	public boolean isEnabled() {
		return true;
	}

}
