package com.choccata.microservices.product_microservice.serviceImpl;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.UUID;

import jakarta.transaction.Transactional;

import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.choccata.microservices.product_microservice.dto.ProductRequest;
import com.choccata.microservices.product_microservice.dto.ProductResponse;
import com.choccata.microservices.product_microservice.entity.Product;
import com.choccata.microservices.product_microservice.exception.BusinessException;
import com.choccata.microservices.product_microservice.exception.enums.BusinessExceptionReason;
import com.choccata.microservices.product_microservice.mapper.ProductMapper;
import com.choccata.microservices.product_microservice.repository.ProductRepository;
import com.choccata.microservices.product_microservice.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final PasswordEncoder encoder;
    private final TextEncryptor encryptor;

    public ProductServiceImpl(
            ProductRepository productRepository,
            ProductMapper productMapper,
            PasswordEncoder encoder,
            TextEncryptor encryptor) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.encoder = encoder;
        this.encryptor = encryptor;

    }

    @Override
    @Transactional
    public ProductResponse add(ProductRequest productRequest) {
        final String encryptedCardNumber = encryptor.encrypt(productRequest.getCardNumber());
        if (productRepository.existsByCardNumber(encryptedCardNumber)) {
            throw new BusinessException(BusinessExceptionReason.ENTITY_EXITS,
                    "La tarjeta con el numero ".concat(productRequest.getCardNumber()));
        }
         String cardHash = sha256(productRequest.getCardNumber());

        if (productRepository.existsByCardNumberHash(cardHash)) {
            throw new BusinessException( BusinessExceptionReason.ENTITY_CONFICT,"Ya existe un producto con ese número de tarjeta");
        }

        Product product = productMapper.toEntity(productRequest);
        product.setPin(encoder.encode(productRequest.getPin()));
        product.setCardNumber(encryptedCardNumber);
        product.setCardNumberHash(cardHash);
        product.setCcv(encryptor.encrypt(productRequest.getCcv().toString()));
        return productMapper.toDto(productRepository.save(product));
    }

    @Override
    public ProductResponse getById(UUID productId) {
        Product product = this.productRepository.findById(productId)
                .orElseThrow(() -> new BusinessException(
                        BusinessExceptionReason.ENTITY_NOT_FOUND,
                        "La tarjeta con el id ".concat(productId.toString())));
        return productMapper.toDto(product);
    }
    @Override
    public boolean existsById(UUID productId) {
        return this.productRepository.existsById(productId);
    }

    public String sha256(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Error hashing", e);
        }
    }

}
