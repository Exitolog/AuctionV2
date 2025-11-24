package by.sergey.belyakov.auctionv2.dto.city.response;

import by.sergey.belyakov.auctionv2.model.enums.Country;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class CityResponseDTO {

	@Schema(description = "Наименование города")
	private String name;

	@Schema(description = "Страна города", implementation = Country.class)
	private Country country;

}
