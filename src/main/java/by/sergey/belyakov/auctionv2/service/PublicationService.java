package by.sergey.belyakov.auctionv2.service;

import by.sergey.belyakov.auctionv2.dto.publication.request.PublicationCreateRequestDTO;
import by.sergey.belyakov.auctionv2.dto.publication.response.PublicationResponseDTO;
import by.sergey.belyakov.auctionv2.model.Publication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface PublicationService {

	PublicationResponseDTO create(PublicationCreateRequestDTO publicationCreateRequestDTO);

	PublicationResponseDTO findById(UUID id);

	List<PublicationResponseDTO> findAll();

	Page<Publication> findAll(Pageable pageable); // TODO()

}
