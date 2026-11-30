package co.saborurbano.restaurante.config;

import co.saborurbano.restaurante.model.Category;
import co.saborurbano.restaurante.repository.CategoryRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class CategoryConverter implements Converter<String,Category> {
    private final CategoryRepository categories;
    public CategoryConverter(CategoryRepository categories){this.categories=categories;}
    @Override public Category convert(String source){
        if(source==null||source.isBlank()) return null;
        try{return categories.findById(Long.valueOf(source)).orElse(null);}catch(NumberFormatException ex){return null;}
    }
}
