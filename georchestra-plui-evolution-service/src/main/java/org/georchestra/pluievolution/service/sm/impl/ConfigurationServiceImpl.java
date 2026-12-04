package org.georchestra.pluievolution.service.sm.impl;

import java.util.LinkedHashMap;
import java.util.Map;

import org.georchestra.pluievolution.core.dto.ConfigurationData;
import org.georchestra.pluievolution.core.dto.EtablissementConfiguration;
import org.georchestra.pluievolution.core.dto.LayerConfiguration;
import org.georchestra.pluievolution.service.bean.Configuration;
import org.georchestra.pluievolution.service.mapper.ConfigurationMapper;
import org.georchestra.pluievolution.service.sm.ConfigurationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@ConfigurationProperties(prefix = "pluievolution.geoserver")
@RequiredArgsConstructor
public class ConfigurationServiceImpl implements ConfigurationService {

    @Value("${application.version}")
    private String version;

    @Value("${pluievolution.geoserver.defaultworkspace}")
    private String layerWorkspace;

    @Value("${pluievolution.geoserver.layerName}")
    private String layerName;

    @Value("${pluievolution.geoserver.layerSRID}")
    private int layerSRID;

    @Value("${etablissement.rm.nom}")
    private String organisationRm;

    @Value("${etablissement.rm.codeinsee}")
    private String codeInseeRm;

    private Map<String, String> attributeMappings = new LinkedHashMap<>();

    private final ConfigurationMapper configMapper;

    @Override
    public ConfigurationData getApplicationVersion() {
        return configMapper.entityToDto(new Configuration(version));
    }

    @Override
    public LayerConfiguration getLayerConfigurations() {
        LayerConfiguration layerConfiguration = new LayerConfiguration();
        layerConfiguration.setLayerName(layerName);
        layerConfiguration.setLayerWorkspace(layerWorkspace);
        layerConfiguration.setLayerProjection("EPSG:" + layerSRID);
        layerConfiguration.setAttributeMappings(attributeMappings);
        return layerConfiguration;
    }

    public void setAttributeMappings(Map<String, String> attributeMappings) {
        this.attributeMappings = attributeMappings;
    }

    public Map<String, String> getAttributeMappings() {
        return attributeMappings;
    }

    @Override
    public EtablissementConfiguration getEtablissementConfiguration() {
        return new EtablissementConfiguration().organisationRm(organisationRm).codeInseeRm(codeInseeRm);
    }
}
