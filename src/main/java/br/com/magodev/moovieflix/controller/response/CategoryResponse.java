package br.com.magodev.moovieflix.controller.response;

import lombok.Builder;

@Builder
public record CategoryResponse(Long id, String name) {}
