package by.sergey.belyakov.auctionv2.model;

import by.sergey.belyakov.auctionv2.model.enums.Country;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cities")
public class City implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@SequenceGenerator(name = "city_id", sequenceName = "city_id_seq", allocationSize = 1)
	@Column(name = "id")
	@Schema(description = "Идентификатор города")
	private Long id;

	@Column(name = "name", nullable = false, unique = true)
	@Schema(description = "Наименование города")
	private String name;

	@Column(name = "country", nullable = false)
	@Enumerated(value = EnumType.STRING)
	@Schema(description = "Страна города")
	private Country country;

}
