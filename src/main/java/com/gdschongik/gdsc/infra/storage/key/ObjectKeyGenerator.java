package com.gdschongik.gdsc.infra.storage.key;

import com.gdschongik.gdsc.domain.common.vo.ObjectKey;

public interface ObjectKeyGenerator {
    ObjectKey generate(String prefix);
}
