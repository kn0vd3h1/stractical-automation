package utils;

import org.springframework.core.type.classreading.MetadataReader;
import org.springframework.core.type.classreading.MetadataReaderFactory;
import org.springframework.core.type.filter.TypeFilter;

import java.io.IOException;

public class PageObjectExclusionFilter implements TypeFilter {
    @Override
    public boolean match(MetadataReader metadataReader, MetadataReaderFactory metadataReaderFactory) throws IOException {
        String[] classPackageComponent = metadataReader.getClassMetadata().getClassName().split("\\.");
        String classPackage = classPackageComponent[1];
        
        return !classPackage.equalsIgnoreCase("base") && !classPackage.equalsIgnoreCase(System.getenv("country"));
    }
}
