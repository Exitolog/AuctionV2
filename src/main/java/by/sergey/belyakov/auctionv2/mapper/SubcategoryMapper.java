package by.sergey.belyakov.auctionv2.mapper;

import by.sergey.belyakov.auctionv2.dto.subcategory.response.SubcategoryResponseDTO;
import by.sergey.belyakov.auctionv2.model.Subcategory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubcategoryMapper {

	SubcategoryResponseDTO toSubcategoryResponseDTO(Subcategory subcategory);

}
