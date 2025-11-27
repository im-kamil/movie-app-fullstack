package com.movieflix.movieApi.dto;
import java.util.List;
public record MoviePageResource(List<MovieDto> movieDtos,
                                Integer PageNumber,
                                Integer PageSize,
                                  int totalElements,
                                  int totalPages,
                                  boolean isLast) {


}
