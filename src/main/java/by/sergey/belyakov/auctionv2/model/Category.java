package by.sergey.belyakov.auctionv2.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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

@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "categories")
public class Category implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "category_id")
	@SequenceGenerator(name = "category_id", sequenceName = "categories_id_seq", allocationSize = 1)
	@Column(name = "id")
	@Schema(description = "Идентификатор категории")
	private Long id;

	@Column(name = "name", nullable = false, unique = true)
	@Schema(description = "Название категории")
	private String name;

}
