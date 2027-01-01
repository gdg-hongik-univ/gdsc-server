package com.gdschongik.gdsc.domain.image.dao;

import com.gdschongik.gdsc.domain.image.domain.Image;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Long> {}
