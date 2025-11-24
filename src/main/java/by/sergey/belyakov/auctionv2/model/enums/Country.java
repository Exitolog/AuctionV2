package by.sergey.belyakov.auctionv2.model.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Country {

	@Schema(description = "Россия")
	RUSSIA("Россия"),

	@Schema(description = "Беларусь")
	BELARUS("Беларусь"),

	@Schema(description = "Казахстан")
	KAZAKHSTAN("Казахстан");

	private final String name;
}
