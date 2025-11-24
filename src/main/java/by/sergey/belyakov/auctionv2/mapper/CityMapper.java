package by.sergey.belyakov.auctionv2.mapper;


import by.sergey.belyakov.auctionv2.dto.city.response.CityResponseDTO;
import by.sergey.belyakov.auctionv2.model.City;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface CityMapper {

//	CityMapper CITY_MAPPER = Mappers.getMapper(CityMapper.class);

	CityResponseDTO toCityResponseDTO(City city);


}
