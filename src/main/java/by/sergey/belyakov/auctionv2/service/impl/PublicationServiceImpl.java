package by.sergey.belyakov.auctionv2.service.impl;

import by.sergey.belyakov.auctionv2.dto.publication.request.PublicationCreateRequestDTO;
import by.sergey.belyakov.auctionv2.dto.publication.response.PublicationResponseDTO;
import by.sergey.belyakov.auctionv2.mapper.PublicationMapper;
import by.sergey.belyakov.auctionv2.model.Publication;
import by.sergey.belyakov.auctionv2.repository.CategoryRepository;
import by.sergey.belyakov.auctionv2.repository.CityRepository;
import by.sergey.belyakov.auctionv2.repository.PublicationRepository;
import by.sergey.belyakov.auctionv2.repository.SubcategoryRepository;
import by.sergey.belyakov.auctionv2.service.PublicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PublicationServiceImpl implements PublicationService {

	private final PublicationRepository publicationRepository;
	private final SubcategoryRepository subcategoryRepository;
	private final CityRepository cityRepository;
	private final CategoryRepository categoryRepository;
	private final PublicationMapper PUBLICATION_MAPPER;

	@Override
	public PublicationResponseDTO create(PublicationCreateRequestDTO publicationCreateRequestDTO) {

		Publication publication = Publication.builder()
				.title(publicationCreateRequestDTO.getTitle())
				.category(categoryRepository.findById(publicationCreateRequestDTO.getCategoryId())
						.orElseThrow( () -> new RuntimeException("Category not found")))
				.subcategory(subcategoryRepository.findById(publicationCreateRequestDTO.getSubcategoryId())
						.orElseThrow( () -> new RuntimeException("Subcategory not found")))
				.description(publicationCreateRequestDTO.getDescription())
				//TODO здесь потом добавить вытягивание из авторизованного пользователя
				.city(cityRepository.findById(1L).get())
				.build();

		Publication publicationSave = publicationRepository.save(publication);

		return PUBLICATION_MAPPER.toPublicationResponseDTO(publicationSave);
	}

	@Override
	public PublicationResponseDTO findById(UUID id) {
		return PUBLICATION_MAPPER.toPublicationResponseDTO(publicationRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Publication not found")));
	}

	@Override
	public List<PublicationResponseDTO> findAll() {
		return publicationRepository.findAll()
				.stream()
				.map(PUBLICATION_MAPPER::toPublicationResponseDTO).toList();
	}

	@Override
	public Page<Publication> findAll(Pageable pageable) {
		return null;
	}
}
