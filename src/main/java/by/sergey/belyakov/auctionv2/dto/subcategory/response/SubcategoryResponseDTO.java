package by.sergey.belyakov.auctionv2.dto.subcategory.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@Schema(description = "DTO для подкатегоории публикации")
public class SubcategoryResponseDTO {

	@Schema(description = "ID подкатегории")
	private Long id;

	@Schema(description = "Название подкатегории")
	private String name;

}
