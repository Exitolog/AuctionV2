package by.sergey.belyakov.auctionv2.service.impl;

import by.sergey.belyakov.auctionv2.dto.city.request.CityRequestDTO;
import by.sergey.belyakov.auctionv2.dto.city.response.CityResponseDTO;
import by.sergey.belyakov.auctionv2.mapper.CityMapper;
import by.sergey.belyakov.auctionv2.model.City;
import by.sergey.belyakov.auctionv2.repository.CityRepository;
import by.sergey.belyakov.auctionv2.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CityServiceImpl implements CityService {

	private final CityRepository cityRepository;
	private final CityMapper CITY_MAPPER;

	@Override
	@Transactional
	public CityResponseDTO save(CityRequestDTO cityRequestDTO) {

		City city = City.builder()
				.name(cityRequestDTO.getName())
				.country(cityRequestDTO.getCountry())
				.build();
		 cityRepository.save(city);

		 return CITY_MAPPER.toCityResponseDTO(city);
	}

	@Override
	public CityResponseDTO findById(Long id) {
		return CITY_MAPPER.toCityResponseDTO(cityRepository.findById(id).
				orElseThrow(() -> new RuntimeException("City not found")));
	}

	@Override
	public CityResponseDTO findByName(String name) {
		return CITY_MAPPER.toCityResponseDTO(cityRepository.findByName(name)
				.orElseThrow(() -> new RuntimeException("City not found")));
	}

	@Override
	public List<City> findAll() {
		return cityRepository.findAll();
	}
}
