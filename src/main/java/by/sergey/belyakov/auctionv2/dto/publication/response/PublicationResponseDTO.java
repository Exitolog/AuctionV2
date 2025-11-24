package by.sergey.belyakov.auctionv2.dto.publication.response;
import by.sergey.belyakov.auctionv2.dto.category.response.CategoryResponseDTO;
import by.sergey.belyakov.auctionv2.dto.subcategory.response.SubcategoryResponseDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Builder
@Getter
@Setter
@Schema(description = "ДТО публикации для ответа")
public class PublicationResponseDTO {

	@Schema(description = "Категория публикации")
	private CategoryResponseDTO category;

	@Schema(description = "Подкатегория публикации")
	private SubcategoryResponseDTO subcategory;

	@Schema(description = "Название публикации")
	private String title;

	@Schema(description = "Описание публикации")
	private String description;

	@Schema(description = "Дата и время создания публикации")
	private LocalDateTime createdDate;

}
