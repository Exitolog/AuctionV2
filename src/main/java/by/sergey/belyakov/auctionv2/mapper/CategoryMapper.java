package by.sergey.belyakov.auctionv2.mapper;

import by.sergey.belyakov.auctionv2.dto.category.response.CategoryResponseDTO;
import by.sergey.belyakov.auctionv2.model.Category;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface CategoryMapper {

	CategoryResponseDTO toCategoryResponseDTO(Category category);

}
