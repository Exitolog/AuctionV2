package by.sergey.belyakov.auctionv2.dto.publication.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Builder
@Getter
@Setter
@Schema(name = "PublicationCreateRequestDTO", description = "DTO на создание нового Publication")
public class PublicationCreateRequestDTO {

	@Schema(description = "Название публикации", type = "string", minLength = 10, maxLength = 50, example = "Чехол на телефон")
	@NotBlank(message = "Publication title не может быть NULL OR EMPTY")
	private String title;

	@Schema(description = "Описание публикации", type = "string", minLength = 10, maxLength = 1000, example = "Чехол на телефон в хорошем состоянии, забирать по адресу")
	@NotBlank(message = "Publication description не может быть NULL OR EMPTY")
	private String description;

	@Schema(description = "ID категории публикации (Телефоны, Одежда, Книги)", type = "long", minLength = 1, example = "1")
	@NotNull(message = "Publication categoryId не может быть NULL")
	private Long categoryId;

	@Schema(description = "ID подкатегории публикации (Apple, Samsung, Huawei)", type = "long", minLength = 1, example = "1")
	@NotNull(message = "Publication subcategoryId не может быть NULL")
	private Long subcategoryId;

//	@Schema(description = "Файл баннера публикации (обязательный)", type = "string", format = "binary")
//	@NotNull(message = "Баннер должен быть предоставлен")
//	private MultipartFile file;
}
