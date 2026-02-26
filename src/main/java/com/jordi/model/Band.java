package com.jordi.model;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="bands")
public class Band {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	@Column(name="name", length=50, nullable=false)
	private String name;
	
	@Column(name="membersNum", nullable=false)
	private int membersNum;
	
	@ManyToOne
	@JoinColumn(nullable=false)
	private Country country;
	
	@ManyToOne
	@JoinColumn(nullable=false)
	private Genre genre;
	
	public Band(int id, String name, int membersNum, Country country, Genre genre) {
		super();
		this.id = id;
		this.name = name;
		this.membersNum = membersNum;
		this.country = country;
		this.genre = genre;
	}
	
	public Band() {
		super();
		this.id = 0;
		this.name = "";
		this.membersNum = 0;
		this.country = new Country();
		this.genre = new Genre();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMembersNum() {
		return membersNum;
	}

	public void setMembersNum(int membersNum) {
		this.membersNum = membersNum;
	}

	public Country getCountry() {
		return country;
	}

	public void setCountry(Country country) {
		this.country = country;
	}

	public Genre getGenre() {
		return genre;
	}

	public void setGenre(Genre genre) {
		this.genre = genre;
	}

	@Override
	public String toString() {
		return "Band [id=" + id + ", name=" + name + ", membersNum=" + membersNum + ", country=" + country + ", genre="
				+ genre + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(country, genre, id, membersNum, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Band other = (Band) obj;
		return Objects.equals(country, other.country) && Objects.equals(genre, other.genre) && id == other.id
				&& membersNum == other.membersNum && Objects.equals(name, other.name);
	}
}
