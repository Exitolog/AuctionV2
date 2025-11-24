package by.sergey.belyakov.auctionv2.model.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Condition {

	@Schema(description = "Новый")
	NEW("Новый"),
	@Schema(description = "Б/У")
	USED("Б/У"),
	@Schema(description = "Неисправно")
	DEFECTIVE("Неисправно");

	private final String name;


}
