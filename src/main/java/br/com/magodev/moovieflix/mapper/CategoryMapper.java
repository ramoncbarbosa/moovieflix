package br.com.magodev.moovieflix.mapper;

import br.com.magodev.moovieflix.controller.request.CategoryRequest;
import br.com.magodev.moovieflix.controller.response.CategoryResponse;
import br.com.magodev.moovieflix.entity.Category;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {
 public static Category toCategory(CategoryRequest categoryRequest){
    return Category
            .builder()
            .name(categoryRequest.name())
            .build();
 }

 public static CategoryResponse toCategoryResponse(Category category){
     return CategoryResponse
             .builder()
             .id(category.getId())
             .name(category.getName())
             .build();
 }
}
