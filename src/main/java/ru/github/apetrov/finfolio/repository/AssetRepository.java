package ru.github.apetrov.finfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.github.apetrov.finfolio.entity.Asset;

import java.util.Optional;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    Optional<Asset> findByTicker(String ticker);
}
