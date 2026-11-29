package com.github.iammuuo.nip.url.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class RedirectTypeConverter
    implements AttributeConverter<RedirectType, String> {

  @Override
  public String convertToDatabaseColumn(RedirectType attribute) {
    return attribute == null ? null : attribute.name().toLowerCase();
  }

  @Override
  public RedirectType convertToEntityAttribute(String dbData) {
    return dbData == null ? null : RedirectType.valueOf(dbData.toUpperCase());
  }
}
