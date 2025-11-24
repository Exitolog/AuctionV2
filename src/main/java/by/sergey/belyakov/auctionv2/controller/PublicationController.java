package by.sergey.belyakov.auctionv2.controller;

import by.sergey.belyakov.auctionv2.dto.publication.request.PublicationCreateRequestDTO;
import by.sergey.belyakov.auctionv2.dto.publication.response.PublicationResponseDTO;
import by.sergey.belyakov.auctionv2.service.PublicationService;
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
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/publications")
@Tag(name = "Publication controller", description = "Котроллер для работы с публикациями")
public class PublicationController {

	private final PublicationService publicationService;

	@PostMapping(value = "/new")
	@Operation(summary = "Создание новой публикации.")
	@ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Публикация успешно создана", content = @Content(schema = @Schema(implementation = PublicationResponseDTO.class)))})
	@ResponseStatus(HttpStatus.CREATED)
	public PublicationResponseDTO createNewPublication(@RequestBody @Valid PublicationCreateRequestDTO publicationCreateRequestDTO) {
		return publicationService.create(publicationCreateRequestDTO);
	}

	@GetMapping(value = "/{id}")
	@Operation(summary = "Получение публикации по id.")
	@ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Публикация успешно получена", content = @Content(schema = @Schema(implementation = PublicationResponseDTO.class)))})
	@ResponseStatus(HttpStatus.OK)
	public PublicationResponseDTO getPublicationById(@PathVariable UUID id) {
		return publicationService.findById(id);
	}

	@GetMapping(value = "/all")
	@Operation(summary = "Получение всех публикации.")
	@ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Публикации успешно получены", content = @Content(schema = @Schema(implementation = PublicationResponseDTO.class)))})
	@ResponseStatus(HttpStatus.OK)
	public List<PublicationResponseDTO> getAllPublication() {
		return publicationService.findAll();
	}


}
