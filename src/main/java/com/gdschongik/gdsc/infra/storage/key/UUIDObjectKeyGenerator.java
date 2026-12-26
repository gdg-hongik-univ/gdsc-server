package com.gdschongik.gdsc.infra.storage.key;

import static com.gdschongik.gdsc.global.common.constant.StorageConstant.OBJECT_KEY_DELIMITER;
import static com.gdschongik.gdsc.global.exception.ErrorCode.STORAGE_INVALID_PATH;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;
import com.gdschongik.gdsc.global.exception.CustomException;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class UUIDObjectKeyGenerator implements ObjectKeyGenerator {

    @Override
    public ObjectKey generate(String prefix) {
        if (prefix == null || prefix.isBlank() || prefix.contains(OBJECT_KEY_DELIMITER)) {
            throw new CustomException(STORAGE_INVALID_PATH);
        }

        return ObjectKey.from(prefix + OBJECT_KEY_DELIMITER + UUID.randomUUID());
    }
}
