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
@Table(name="concerts")
public class Concert {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private Integer id;
	
	@Column(name="price", nullable=false, precision=5, scale=2)
	private BigDecimal price;
	
	@ManyToOne
	@JoinColumn(nullable=false)
	private Band band;
	
	@ManyToOne
	@JoinColumn(nullable=false)
	private Country country;

	public Concert(Integer id, BigDecimal price, Band band, Country country) {
		super();
		this.id = id;
		this.price = price;
		this.band = band;
		this.country = country;
	}
	
	public Concert() {
		super();
		this.id = 0;
		this.price = BigDecimal.ZERO;
		this.band = new Band();
		this.country = new Country();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public Country getCountry() {
		return country;
	}

	public void setCountry(Country country) {
		this.country = country;
	}

	@Override
	public String toString() {
		return "Concert [id=" + id + ", price=" + price + ", band=" + band + ", country=" + country + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(band, country, id, price);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Concert other = (Concert) obj;
		return Objects.equals(band, other.band) && Objects.equals(country, other.country)
				&& Objects.equals(id, other.id) && Objects.equals(price, other.price);
	}
}
