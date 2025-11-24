package by.sergey.belyakov.auctionv2.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 *
 */

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "subcategories")
public class Subcategory implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "subcategories_id")
	@SequenceGenerator(name = "subcategories_id", sequenceName = "subcategories_id_seq", allocationSize = 1)
	@Column(name = "id")
	@Schema(description = "Идентификатор подкатегории")
	private Long id;

	@Column(name = "name", nullable = false, unique = true)
	@Schema(description = "Название подкатегории")
	private String name;

	@ManyToOne(fetch = FetchType.EAGER)
	@Schema(description = "Категория")
	private Category category;

}
