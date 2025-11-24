package by.sergey.belyakov.auctionv2.dto.city.request;

import by.sergey.belyakov.auctionv2.model.enums.Country;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class CityRequestDTO {

	@Schema(description = "Наименование города")
	@NotBlank(message = "Наименование города не может быть пустым")
	private String name;

	@Schema(description = "Страна города", implementation = Country.class)
	@NotNull(message = "Страна города обязательна")
	private Country country;

}
