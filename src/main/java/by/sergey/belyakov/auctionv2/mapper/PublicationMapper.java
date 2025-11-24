package by.sergey.belyakov.auctionv2.mapper;

import by.sergey.belyakov.auctionv2.dto.publication.response.PublicationResponseDTO;
import by.sergey.belyakov.auctionv2.model.Publication;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class, SubcategoryMapper.class, CityMapper.class})
public interface PublicationMapper {

	PublicationResponseDTO toPublicationResponseDTO(Publication publication);
}
