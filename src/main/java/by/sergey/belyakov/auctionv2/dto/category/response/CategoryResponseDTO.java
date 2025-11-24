package by.sergey.belyakov.auctionv2.dto.category.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@Schema(description = "DTO для категории публикации")
public class CategoryResponseDTO {


	@Schema(description = "Идентификатор категории", type = "long", example = "1")
	private Long id;

	@Schema(description = "Уникальное название категории", type = "string", example = "Книги")
	private String name;

}
