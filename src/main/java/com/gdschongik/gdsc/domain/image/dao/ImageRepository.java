package com.gdschongik.gdsc.domain.image.dao;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.domain.image.domain.Image;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Long> {

    Optional<Image> findByObjectKey(ObjectKey objectKey);
}
