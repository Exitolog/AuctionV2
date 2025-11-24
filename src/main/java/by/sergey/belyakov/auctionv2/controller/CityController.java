package by.sergey.belyakov.auctionv2.controller;

import by.sergey.belyakov.auctionv2.dto.city.request.CityRequestDTO;
import by.sergey.belyakov.auctionv2.dto.city.response.CityResponseDTO;
import by.sergey.belyakov.auctionv2.model.City;
import by.sergey.belyakov.auctionv2.service.CityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/city")
@Tag(name = "City controller", description = "Котроллер для работы с городами")
public class CityController {

	private final CityService cityService;


	@GetMapping("/{id}")
	@Operation(summary = "Получение города по id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Город успешно найден", content = @Content(schema = @Schema(implementation = CityResponseDTO.class)))})
	@ResponseStatus(HttpStatus.OK)
	public CityResponseDTO getCity(@PathVariable Long id) {
		return cityService.findById(id);
	}

	@PostMapping
	@Operation(summary = "Добавление нового города.")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Город успешно добавлен", content = @Content(schema = @Schema(implementation = CityResponseDTO.class)))})
	@ResponseStatus(HttpStatus.CREATED)
	public CityResponseDTO save(@Valid @RequestBody CityRequestDTO cityRequestDTO) {
		return cityService.save(cityRequestDTO);
	}

	@GetMapping("/all")
	@Operation(summary = "Получение всех городов")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Города успешно получены", content = @Content(schema = @Schema(implementation = City.class)))})
	@ResponseStatus(HttpStatus.OK)
	public List<City> findAll() {
		return cityService.findAll();
	}

}
