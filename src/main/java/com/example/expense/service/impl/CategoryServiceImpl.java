package com.example.expense.service.impl;

import com.example.expense.dto.CategoryDto;
import com.example.expense.entity.Category;
import com.example.expense.exceptions.ResourceNotFoundException;
import com.example.expense.mapper.CategoryMapper;
import com.example.expense.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.expense.repository.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
public class CategoryServiceImpl implements CategoryService {
    private CategoryRepository categoryRepository;



    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        // convert Category to Category entity
        Category category = CategoryMapper.mapToCategory(categoryDto);

        //save category object into database table - categories
       Category savedCategory =  categoryRepository.save(category);

       // convert savedCategory to CategoryDto

        return CategoryMapper.mapToCategoryDto(savedCategory);
    }



    @Override
    public CategoryDto getCategoryById(Long categoryId) {
      Category category =   categoryRepository.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException("Category not found with id:"+categoryId));


        return CategoryMapper.mapToCategoryDto(category);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
        .map((category)->CategoryMapper.mapToCategoryDto(category))
                .collect(Collectors.toList());
     }

    @Override
    public CategoryDto updateCategory(Long categoryId, CategoryDto categoryDto) {
        // get category entity from the database by category id
       Category category =  categoryRepository.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException("Category not found with id:"+categoryId));
        // update the category entity object and save to database table
        category.setName(categoryDto.name());
        Category updateCategory =  categoryRepository.save(category);
        return CategoryMapper.mapToCategoryDto(updateCategory);
    }

    @Override
    public void deleteCategory(Long categoryId) {
       // check if a category with given if exists in a database
        Category category =  categoryRepository.findById(categoryId)
                .orElseThrow(()->new ResourceNotFoundException("Category not found with id:"+categoryId));
        categoryRepository.delete(category);

    }
}
