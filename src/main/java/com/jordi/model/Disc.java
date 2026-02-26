package com.jordi.model;

import java.math.BigDecimal;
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
@Table(name="discs")
public class Disc {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private Integer id;
	
	@Column(name="songsNum", nullable=false)	
	private Integer songsNum;
	
	@Column(name="title", length = 95, nullable=false)
	private String title;
	
	@Column(name="price", nullable=false, precision=5, scale=2)
	private BigDecimal price;
	
	@ManyToOne
	@JoinColumn(nullable=false)
	private Band band;

	public Disc(Integer id, Integer songsNum, String title, BigDecimal price, Band band) {
		super();
		this.id = id;
		this.songsNum = songsNum;
		this.title = title;
		this.price = price;
		this.band = band;
	}

	public Disc() {
		super();
		this.id = 0;
		this.title = "";
		this.songsNum = 0;
		this.price = BigDecimal.ZERO;
		this.band = new Band();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getSongsNum() {
		return songsNum;
	}

	public void setSongsNum(Integer numCanciones) {
		this.songsNum = numCanciones;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Band getBand() {
		return band;
	}

	public void setBand(Band band) {
		this.band = band;
	}

	@Override
	public String toString() {
		return "Disc [id=" + id + ", songsNum=" + songsNum + ", title=" + title + ", price=" + price + ", band="
				+ band + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(band, id, songsNum, price, title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Disc other = (Disc) obj;
		return Objects.equals(band, other.band) && Objects.equals(id, other.id)
				&& Objects.equals(songsNum, other.songsNum) && Objects.equals(price, other.price)
				&& Objects.equals(title, other.title);
	}
}
