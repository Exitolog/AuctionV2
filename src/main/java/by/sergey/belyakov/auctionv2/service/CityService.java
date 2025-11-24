package by.sergey.belyakov.auctionv2.service;

import by.sergey.belyakov.auctionv2.dto.city.request.CityRequestDTO;
import by.sergey.belyakov.auctionv2.dto.city.response.CityResponseDTO;
import by.sergey.belyakov.auctionv2.model.City;

import java.util.List;

public interface CityService {

	CityResponseDTO save(CityRequestDTO cityRequestDTO);

	CityResponseDTO findById(Long id);

	CityResponseDTO findByName(String name);

	List<City> findAll();

}
