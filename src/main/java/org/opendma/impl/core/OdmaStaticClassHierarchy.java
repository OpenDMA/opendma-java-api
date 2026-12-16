package org.opendma.impl.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

import org.opendma.api.OdmaClass;
import org.opendma.api.OdmaCommonNames;
import org.opendma.api.OdmaGuid;
import org.opendma.api.OdmaId;
import org.opendma.api.OdmaLegalHold;
import org.opendma.api.OdmaObject;
import org.opendma.api.OdmaProperty;
import org.opendma.api.OdmaPropertyInfo;
import org.opendma.api.OdmaQName;
import org.opendma.api.OdmaRepository;
import org.opendma.exceptions.OdmaAccessDeniedException;
import org.opendma.exceptions.OdmaInvalidDataTypeException;
import org.opendma.exceptions.OdmaObjectNotFoundException;
import org.opendma.exceptions.OdmaRuntimeException;

public class OdmaStaticClassHierarchy {

    private Map<PropertyInfoKey, OdmaStaticSystemPropertyInfo> propertyInfos = new HashMap<PropertyInfoKey, OdmaStaticSystemPropertyInfo>();

    protected Map<OdmaQName, OdmaStaticSystemClass> classInfos = new HashMap<OdmaQName, OdmaStaticSystemClass>();

    protected Map<OdmaId, OdmaObject> allAvailableObjects = new HashMap<OdmaId, OdmaObject>();
    
    protected Map<OdmaQName, OdmaProperty> repositoryObjectProperties = new HashMap<OdmaQName, OdmaProperty>();
    
    protected OdmaId repositoryId;
   
    protected OdmaRepository repositoryObject;
    
    protected OdmaIdProvider idProvider;
    
    private static class PropertyInfoKey {
        private PropertyInfoKey(OdmaQName className, OdmaQName propertyName) {
            this.className = className;
            this.propertyName = propertyName;
        }
        OdmaQName className;
        OdmaQName propertyName;
        @Override
        public int hashCode() {
            return Objects.hash(className, propertyName);
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null)
                return false;
            if (getClass() != obj.getClass())
                return false;
            PropertyInfoKey other = (PropertyInfoKey) obj;
            return Objects.equals(className, other.className) && Objects.equals(propertyName, other.propertyName);
        }
    }

    public OdmaStaticSystemPropertyInfo getPropertyInfo(OdmaQName className, OdmaQName propertyName) {
        return propertyInfos.get(new PropertyInfoKey(className, propertyName));
    }

    protected void registerPropertyInfo(OdmaQName className, OdmaQName propertyName, OdmaStaticSystemPropertyInfo propertyInfo) {
        propertyInfos.put(new PropertyInfoKey(className, propertyName), propertyInfo);
    }

    public OdmaStaticSystemClass getClassInfo(OdmaQName name) {
        return classInfos.get(name);
    }

    public OdmaObject getObjectById(OdmaId id) throws OdmaObjectNotFoundException {
        OdmaObject o = allAvailableObjects.get(id);
        if(o == null) {
            throw new OdmaObjectNotFoundException(repositoryId, id);
        }
        return o;
    }
    
    public Map<OdmaId, OdmaObject> getAllObjectsById() {
        return allAvailableObjects;
    }
    
    public Map<OdmaQName,OdmaStaticSystemClass> getAllClassesByName() {
        return classInfos;
    }
    
    public Map<OdmaQName, OdmaProperty> getRepositoryObjectProperties() {
        return repositoryObjectProperties;
    }
    
    public interface OdmaIdProvider
    {
        OdmaId generatePropertyInfoId(OdmaPropertyInfo propInfo);
        OdmaId generateClassInfoId(OdmaClass cls);
    }
    
    public OdmaStaticClassHierarchy(String repoName, String repoDisplayName, OdmaId repositoryId, OdmaId repositoryObjectId, OdmaIdProvider idProvider) throws OdmaInvalidDataTypeException, OdmaAccessDeniedException {
        this.idProvider = idProvider;
        this.repositoryId = repositoryId;
        buildClassHierarchy();
        buildRepositoryObject(repoName, repoDisplayName, repositoryObjectId);
        generateIds();
        buildAllAvaialbleObjectsMap();
    }
    
    public OdmaStaticClassHierarchy(String repoName, String repoDisplayName, OdmaId repositoryId, OdmaId repositoryObjectId) throws OdmaInvalidDataTypeException, OdmaAccessDeniedException {
        this.idProvider =  new DefaultIdProvider();
        this.repositoryId = repositoryId;
        buildClassHierarchy();
        buildRepositoryObject(repoName, repoDisplayName, repositoryObjectId);
        generateIds();
        buildAllAvaialbleObjectsMap();
    }
    
    public OdmaStaticClassHierarchy(OdmaId repositoryId, OdmaRepository repo, OdmaIdProvider idProvider) throws OdmaInvalidDataTypeException, OdmaAccessDeniedException {
        this.idProvider = idProvider;
        this.repositoryId = repositoryId;
        buildClassHierarchy();
        repositoryObject = repo;
        setRepositoryObject();
        generateIds();
        buildAllAvaialbleObjectsMap();
    }
    
    public OdmaStaticClassHierarchy(OdmaId repositoryId, OdmaRepository repo) throws OdmaInvalidDataTypeException, OdmaAccessDeniedException {
        this.idProvider =  new DefaultIdProvider();
        this.repositoryId = repositoryId;
        buildClassHierarchy();
        repositoryObject = repo;
        setRepositoryObject();
        generateIds();
        buildAllAvaialbleObjectsMap();
    }

    protected void buildAllAvaialbleObjectsMap() {
        // all properties
        Iterator<OdmaStaticSystemPropertyInfo> itPropertyInfos = propertyInfos.values().iterator();
        while(itPropertyInfos.hasNext()) {
            OdmaStaticSystemPropertyInfo pi = itPropertyInfos.next();
            allAvailableObjects.put(pi.getId(),pi);
        }
        // all classes
        Iterator<OdmaStaticSystemClass> itClassInfos = classInfos.values().iterator();
        while(itClassInfos.hasNext()) {
            OdmaStaticSystemClass ci = (OdmaStaticSystemClass)itClassInfos.next();
            allAvailableObjects.put(ci.getId(),ci);
        }
        // the repository
        allAvailableObjects.put(repositoryObject.getId(),repositoryObject);
    }

    protected void buildRepositoryObject(String name, String displayName, OdmaId repositoryObjectId) throws OdmaInvalidDataTypeException, OdmaAccessDeniedException {
        Iterable<OdmaLegalHold> allLegalHolds = new ArrayList<OdmaLegalHold>(0);
        OdmaStaticSystemRepository repo = new OdmaStaticSystemRepository(repositoryObjectProperties, name, displayName, repositoryId, repositoryObjectId, getClassInfo(OdmaCommonNames.CLASS_OBJECT), rootAspects, allLegalHolds);
        repo.patchClass(getClassInfo(OdmaCommonNames.CLASS_REPOSITORY));
        repositoryObject = repo;
        setRepositoryObject();
    }

    protected void setRepositoryObject() throws OdmaInvalidDataTypeException, OdmaAccessDeniedException {
        Iterator<OdmaStaticSystemPropertyInfo> itPropertyInfos = propertyInfos.values().iterator();
        while(itPropertyInfos.hasNext()) {
            OdmaStaticSystemPropertyInfo pi = itPropertyInfos.next();
            pi.patchRepository(repositoryObject);
        }
        Iterator<OdmaStaticSystemClass> itClassInfos = classInfos.values().iterator();
        while(itClassInfos.hasNext()) {
            OdmaStaticSystemClass ci = itClassInfos.next();
            ci.patchRepository(repositoryObject);
        }
    }
    
    protected HashMap<OdmaQName, ArrayList<OdmaClass>> subClassesArrayLists = new HashMap<OdmaQName, ArrayList<OdmaClass>>();
    
    private ArrayList<OdmaClass> getInternalSubClassesArrayList(OdmaQName className) {
        ArrayList<OdmaClass> result = subClassesArrayLists.get(className);
        if(result != null) {
            return result;
        }
        synchronized(subClassesArrayLists) {
            result = subClassesArrayLists.get(className);
            if(result != null) {
                return result;
            }
            result = new ArrayList<OdmaClass>();
            subClassesArrayLists.put(className,result);
            return result;
        }
    }
    
    public Iterable<OdmaClass> getSubClasses(final OdmaQName className) {
        return new Iterable<OdmaClass>() {
            public Iterator<OdmaClass> iterator() {
                final Iterator<OdmaClass> it = getInternalSubClassesArrayList(className).iterator();
                return new Iterator<OdmaClass>() {

                    public boolean hasNext() {
                        return it.hasNext();
                    }

                    public OdmaClass next() {
                        return it.next();
                    }

                    public void remove() {
                        throw new OdmaRuntimeException("Class hierarchy cannot be modified via this method");
                    }
                };
            }
        };
    }
    
    public void registerSubClass(OdmaQName superClassName, OdmaClass subClass) {
        if(!superClassName.equals(subClass.getSuperClass().getQName())) {
            throw new OdmaRuntimeException("Name of super class does not equal registered super class");
        }
        ArrayList<OdmaClass> subClasses = getInternalSubClassesArrayList(superClassName);
        synchronized(subClasses) {
            for(OdmaClass c : subClasses) {
                if(c.getQName().equals(subClass.getQName())) {
                    throw new OdmaRuntimeException("registerSubClass failed. Subclass with same name already exists: "+subClass.getQName().toString());
                }
            }
            subClasses.add(subClass);
        }
    }
    
    public void registerAspectUsage(OdmaQName aspectName, OdmaClass usingClass) {
        ArrayList<OdmaClass> subClasses = getInternalSubClassesArrayList(aspectName);
        synchronized(subClasses) {
            for(OdmaClass c : subClasses) {
                if(c.getQName().equals(usingClass.getQName())) {
                    throw new OdmaRuntimeException("registerAspectUsage failed. Usage already registered for name: "+usingClass.getQName().toString());
                }
            }
            subClasses.add(usingClass);
        }
    }
    
    protected ArrayList<OdmaClass> rootAspects = new ArrayList<OdmaClass>();
    
    public void registerRootAspect(OdmaClass aspect) {
        synchronized(rootAspects) {
            for(OdmaClass c : rootAspects) {
                if(c.getQName().equals(aspect.getQName())) {
                    throw new OdmaRuntimeException("registerRootAspect failed. Root Aspect with same name already exists: "+aspect.getQName().toString());
                }
            }
            rootAspects.add(aspect);
        }
    }
    
    public Iterable<OdmaClass> getRootAspects() {
        return rootAspects;
    }
    
    public boolean isOrIsAncestorOf(OdmaClass c, OdmaQName testAgainst) {
        OdmaClass test = c;
        HashMap<OdmaQName, Boolean> noLoopTest = new HashMap<OdmaQName, Boolean>();
        while(test != null) {
            noLoopTest.put(test.getQName(),Boolean.TRUE);
            if(test.getQName().equals(testAgainst)) {
                return true;
            }
            test = test.getSuperClass();
            if((test != null)&&(noLoopTest.containsKey(test.getQName()))) {
                throw new OdmaRuntimeException("Loop in class hierarchy of "+c.getQName());
            }
        }
        return false;
    }
    
    public boolean isOrIsExtending(OdmaClass c, OdmaQName testAgainst)
    {
        // test super class relationship
        if(isOrIsAncestorOf(c,testAgainst)) {
            return true;
        }
        // test aspects
        Iterable<OdmaClass> aspects = c.getIncludedAspects();
        if(aspects != null) {
            Iterator<OdmaClass> itAspects = aspects.iterator();
            while(itAspects.hasNext()) {
                OdmaClass aspect = (OdmaClass)itAspects.next();
                if(isOrIsAncestorOf(aspect,testAgainst)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void updateRepositoryObject(Map<OdmaQName, OdmaProperty> properties) {
        // remove id from map
        allAvailableObjects.remove(repositoryObject.getId());
        // copy all system values that must not be changed
        properties.put(OdmaCommonNames.PROPERTY_ID, repositoryObjectProperties.get(OdmaCommonNames.PROPERTY_ID));
        properties.put(OdmaCommonNames.PROPERTY_GUID, repositoryObjectProperties.get(OdmaCommonNames.PROPERTY_GUID));
        properties.put(OdmaCommonNames.PROPERTY_REPOSITORY, repositoryObjectProperties.get(OdmaCommonNames.PROPERTY_REPOSITORY));
        properties.put(OdmaCommonNames.PROPERTY_ROOTCLASS, repositoryObjectProperties.get(OdmaCommonNames.PROPERTY_ROOTCLASS));
        properties.put(OdmaCommonNames.PROPERTY_ROOTASPECTS, repositoryObjectProperties.get(OdmaCommonNames.PROPERTY_ROOTASPECTS));
        // replace properties
        repositoryObjectProperties.clear();
        repositoryObjectProperties.putAll(properties);
        // put back in map
        allAvailableObjects.put(repositoryObject.getId(), repositoryObject);
    }
    
    private class DefaultIdProvider implements OdmaIdProvider {

        @Override
        public OdmaId generatePropertyInfoId(OdmaPropertyInfo propInfo) {
            return new OdmaId(propInfo.getNamespace()+"Property"+propInfo.getName());
        }

        @Override
        public OdmaId generateClassInfoId(OdmaClass cls) {
            return new OdmaId(cls.getNamespace()+"Class"+cls.getName());
        }
        
    }

    protected void generateIds() throws OdmaInvalidDataTypeException, OdmaAccessDeniedException {
        Iterator<OdmaStaticSystemPropertyInfo> itPropertyInfos = propertyInfos.values().iterator();
        while(itPropertyInfos.hasNext()) {
            OdmaStaticSystemPropertyInfo pi = itPropertyInfos.next();
            OdmaId piId = idProvider.generatePropertyInfoId(pi);
            OdmaGuid piGuid = new OdmaGuid(piId, repositoryId);
            pi.patchIds(piId,piGuid);
        }
        Iterator<OdmaStaticSystemClass> itClassInfos = classInfos.values().iterator();
        while(itClassInfos.hasNext()) {
            OdmaStaticSystemClass ci = itClassInfos.next();
            OdmaId ciId = idProvider.generateClassInfoId(ci);
            OdmaGuid ciGuid = new OdmaGuid(ciId, repositoryId);
            ci.patchIds(ciId,ciGuid);
        }
    }
    
    public boolean getRetrievable(OdmaQName className) {
        return false;
    }
    
    public boolean getSearchable(OdmaQName className) {
        return false;
    }
    
    public boolean getFullTextSearchable(OdmaQName className) {
        return false;
    }
    
    public boolean getFilterable(OdmaQName className, OdmaQName propertyName) {
        return false;
    }
    
    public void buildClassHierarchy() throws OdmaInvalidDataTypeException, OdmaAccessDeniedException
    {
        ArrayList<OdmaClass> declaredAspects;
        ArrayList<OdmaPropertyInfo> declaredProperties;
        OdmaStaticSystemClass ssc;

        registerPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_CLASS, new OdmaStaticSystemPropertyInfoObjectClass(getFilterable(OdmaCommonNames.CLASS_OBJECT,OdmaCommonNames.PROPERTY_CLASS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_ASPECTS, new OdmaStaticSystemPropertyInfoObjectAspects(getFilterable(OdmaCommonNames.CLASS_OBJECT,OdmaCommonNames.PROPERTY_ASPECTS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_ID, new OdmaStaticSystemPropertyInfoObjectId(getFilterable(OdmaCommonNames.CLASS_OBJECT,OdmaCommonNames.PROPERTY_ID)));
        registerPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_GUID, new OdmaStaticSystemPropertyInfoObjectGuid(getFilterable(OdmaCommonNames.CLASS_OBJECT,OdmaCommonNames.PROPERTY_GUID)));
        registerPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_REPOSITORY, new OdmaStaticSystemPropertyInfoObjectRepository(getFilterable(OdmaCommonNames.CLASS_OBJECT,OdmaCommonNames.PROPERTY_REPOSITORY)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_NAME, new OdmaStaticSystemPropertyInfoClassName(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_NAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_NAMESPACE, new OdmaStaticSystemPropertyInfoClassNamespace(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_NAMESPACE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_DISPLAYNAME, new OdmaStaticSystemPropertyInfoClassDisplayName(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_DISPLAYNAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SUPERCLASS, new OdmaStaticSystemPropertyInfoClassSuperClass(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_SUPERCLASS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_INCLUDEDASPECTS, new OdmaStaticSystemPropertyInfoClassIncludedAspects(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_INCLUDEDASPECTS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_DECLAREDPROPERTIES, new OdmaStaticSystemPropertyInfoClassDeclaredProperties(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_DECLAREDPROPERTIES)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_PROPERTIES, new OdmaStaticSystemPropertyInfoClassProperties(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_PROPERTIES)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_ASPECT, new OdmaStaticSystemPropertyInfoClassAspect(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_ASPECT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_HIDDEN, new OdmaStaticSystemPropertyInfoClassHidden(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_HIDDEN)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SYSTEM, new OdmaStaticSystemPropertyInfoClassSystem(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_SYSTEM)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_RETRIEVABLE, new OdmaStaticSystemPropertyInfoClassRetrievable(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_RETRIEVABLE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SEARCHABLE, new OdmaStaticSystemPropertyInfoClassSearchable(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_SEARCHABLE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_FULLTEXTSEARCHABLE, new OdmaStaticSystemPropertyInfoClassFullTextSearchable(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_FULLTEXTSEARCHABLE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SUBCLASSES, new OdmaStaticSystemPropertyInfoClassSubClasses(getFilterable(OdmaCommonNames.CLASS_CLASS,OdmaCommonNames.PROPERTY_SUBCLASSES)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_NAME, new OdmaStaticSystemPropertyInfoPropertyInfoName(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_NAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_NAMESPACE, new OdmaStaticSystemPropertyInfoPropertyInfoNamespace(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_NAMESPACE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_DISPLAYNAME, new OdmaStaticSystemPropertyInfoPropertyInfoDisplayName(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_DISPLAYNAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_DATATYPE, new OdmaStaticSystemPropertyInfoPropertyInfoDataType(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_DATATYPE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_REFERENCECLASS, new OdmaStaticSystemPropertyInfoPropertyInfoReferenceClass(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_REFERENCECLASS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_MULTIVALUE, new OdmaStaticSystemPropertyInfoPropertyInfoMultiValue(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_MULTIVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_REQUIRED, new OdmaStaticSystemPropertyInfoPropertyInfoRequired(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_REQUIRED)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_READONLY, new OdmaStaticSystemPropertyInfoPropertyInfoReadOnly(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_READONLY)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_HIDDEN, new OdmaStaticSystemPropertyInfoPropertyInfoHidden(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_HIDDEN)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_SYSTEM, new OdmaStaticSystemPropertyInfoPropertyInfoSystem(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_SYSTEM)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_FILTERABLE, new OdmaStaticSystemPropertyInfoPropertyInfoFilterable(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_FILTERABLE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_CHOICES, new OdmaStaticSystemPropertyInfoPropertyInfoChoices(getFilterable(OdmaCommonNames.CLASS_PROPERTYINFO,OdmaCommonNames.PROPERTY_CHOICES)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_DISPLAYNAME, new OdmaStaticSystemPropertyInfoChoiceValueDisplayName(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_DISPLAYNAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_STRINGVALUE, new OdmaStaticSystemPropertyInfoChoiceValueStringValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_STRINGVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_INTEGERVALUE, new OdmaStaticSystemPropertyInfoChoiceValueIntegerValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_INTEGERVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_SHORTVALUE, new OdmaStaticSystemPropertyInfoChoiceValueShortValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_SHORTVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_LONGVALUE, new OdmaStaticSystemPropertyInfoChoiceValueLongValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_LONGVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_FLOATVALUE, new OdmaStaticSystemPropertyInfoChoiceValueFloatValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_FLOATVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_DOUBLEVALUE, new OdmaStaticSystemPropertyInfoChoiceValueDoubleValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_DOUBLEVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_BOOLEANVALUE, new OdmaStaticSystemPropertyInfoChoiceValueBooleanValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_BOOLEANVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_DATETIMEVALUE, new OdmaStaticSystemPropertyInfoChoiceValueDateTimeValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_DATETIMEVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_BINARYVALUE, new OdmaStaticSystemPropertyInfoChoiceValueBinaryValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_BINARYVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_REFERENCEVALUE, new OdmaStaticSystemPropertyInfoChoiceValueReferenceValue(getFilterable(OdmaCommonNames.CLASS_CHOICEVALUE,OdmaCommonNames.PROPERTY_REFERENCEVALUE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_REPOSITORYID, new OdmaStaticSystemPropertyInfoRepositoryRepositoryId(getFilterable(OdmaCommonNames.CLASS_REPOSITORY,OdmaCommonNames.PROPERTY_REPOSITORYID)));
        registerPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_NAME, new OdmaStaticSystemPropertyInfoRepositoryName(getFilterable(OdmaCommonNames.CLASS_REPOSITORY,OdmaCommonNames.PROPERTY_NAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_DISPLAYNAME, new OdmaStaticSystemPropertyInfoRepositoryDisplayName(getFilterable(OdmaCommonNames.CLASS_REPOSITORY,OdmaCommonNames.PROPERTY_DISPLAYNAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTCLASS, new OdmaStaticSystemPropertyInfoRepositoryRootClass(getFilterable(OdmaCommonNames.CLASS_REPOSITORY,OdmaCommonNames.PROPERTY_ROOTCLASS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTASPECTS, new OdmaStaticSystemPropertyInfoRepositoryRootAspects(getFilterable(OdmaCommonNames.CLASS_REPOSITORY,OdmaCommonNames.PROPERTY_ROOTASPECTS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTFOLDER, new OdmaStaticSystemPropertyInfoRepositoryRootFolder(getFilterable(OdmaCommonNames.CLASS_REPOSITORY,OdmaCommonNames.PROPERTY_ROOTFOLDER)));
        registerPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ALLLEGALHOLDS, new OdmaStaticSystemPropertyInfoRepositoryAllLegalHolds(getFilterable(OdmaCommonNames.CLASS_REPOSITORY,OdmaCommonNames.PROPERTY_ALLLEGALHOLDS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_AUDITSTAMPED, OdmaCommonNames.PROPERTY_CREATEDAT, new OdmaStaticSystemPropertyInfoAuditStampedCreatedAt(getFilterable(OdmaCommonNames.CLASS_AUDITSTAMPED,OdmaCommonNames.PROPERTY_CREATEDAT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_AUDITSTAMPED, OdmaCommonNames.PROPERTY_CREATEDBY, new OdmaStaticSystemPropertyInfoAuditStampedCreatedBy(getFilterable(OdmaCommonNames.CLASS_AUDITSTAMPED,OdmaCommonNames.PROPERTY_CREATEDBY)));
        registerPropertyInfo(OdmaCommonNames.CLASS_AUDITSTAMPED, OdmaCommonNames.PROPERTY_LASTMODIFIEDAT, new OdmaStaticSystemPropertyInfoAuditStampedLastModifiedAt(getFilterable(OdmaCommonNames.CLASS_AUDITSTAMPED,OdmaCommonNames.PROPERTY_LASTMODIFIEDAT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_AUDITSTAMPED, OdmaCommonNames.PROPERTY_LASTMODIFIEDBY, new OdmaStaticSystemPropertyInfoAuditStampedLastModifiedBy(getFilterable(OdmaCommonNames.CLASS_AUDITSTAMPED,OdmaCommonNames.PROPERTY_LASTMODIFIEDBY)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_TITLE, new OdmaStaticSystemPropertyInfoDocumentTitle(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_TITLE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSION, new OdmaStaticSystemPropertyInfoDocumentVersion(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_VERSION)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSIONCOLLECTION, new OdmaStaticSystemPropertyInfoDocumentVersionCollection(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_VERSIONCOLLECTION)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSIONINDEPENDENTID, new OdmaStaticSystemPropertyInfoDocumentVersionIndependentId(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_VERSIONINDEPENDENTID)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSIONINDEPENDENTGUID, new OdmaStaticSystemPropertyInfoDocumentVersionIndependentGuid(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_VERSIONINDEPENDENTGUID)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CONTENTELEMENTS, new OdmaStaticSystemPropertyInfoDocumentContentElements(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_CONTENTELEMENTS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_COMBINEDCONTENTTYPE, new OdmaStaticSystemPropertyInfoDocumentCombinedContentType(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_COMBINEDCONTENTTYPE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_PRIMARYCONTENTELEMENT, new OdmaStaticSystemPropertyInfoDocumentPrimaryContentElement(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_PRIMARYCONTENTELEMENT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CHECKEDOUT, new OdmaStaticSystemPropertyInfoDocumentCheckedOut(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_CHECKEDOUT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CHECKEDOUTAT, new OdmaStaticSystemPropertyInfoDocumentCheckedOutAt(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_CHECKEDOUTAT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CHECKEDOUTBY, new OdmaStaticSystemPropertyInfoDocumentCheckedOutBy(getFilterable(OdmaCommonNames.CLASS_DOCUMENT,OdmaCommonNames.PROPERTY_CHECKEDOUTBY)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CONTENTELEMENT, OdmaCommonNames.PROPERTY_CONTENTTYPE, new OdmaStaticSystemPropertyInfoContentElementContentType(getFilterable(OdmaCommonNames.CLASS_CONTENTELEMENT,OdmaCommonNames.PROPERTY_CONTENTTYPE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CONTENTELEMENT, OdmaCommonNames.PROPERTY_POSITION, new OdmaStaticSystemPropertyInfoContentElementPosition(getFilterable(OdmaCommonNames.CLASS_CONTENTELEMENT,OdmaCommonNames.PROPERTY_POSITION)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DATACONTENTELEMENT, OdmaCommonNames.PROPERTY_CONTENT, new OdmaStaticSystemPropertyInfoDataContentElementContent(getFilterable(OdmaCommonNames.CLASS_DATACONTENTELEMENT,OdmaCommonNames.PROPERTY_CONTENT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DATACONTENTELEMENT, OdmaCommonNames.PROPERTY_SIZE, new OdmaStaticSystemPropertyInfoDataContentElementSize(getFilterable(OdmaCommonNames.CLASS_DATACONTENTELEMENT,OdmaCommonNames.PROPERTY_SIZE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_DATACONTENTELEMENT, OdmaCommonNames.PROPERTY_FILENAME, new OdmaStaticSystemPropertyInfoDataContentElementFileName(getFilterable(OdmaCommonNames.CLASS_DATACONTENTELEMENT,OdmaCommonNames.PROPERTY_FILENAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_REFERENCECONTENTELEMENT, OdmaCommonNames.PROPERTY_LOCATION, new OdmaStaticSystemPropertyInfoReferenceContentElementLocation(getFilterable(OdmaCommonNames.CLASS_REFERENCECONTENTELEMENT,OdmaCommonNames.PROPERTY_LOCATION)));
        registerPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_VERSIONS, new OdmaStaticSystemPropertyInfoVersionCollectionVersions(getFilterable(OdmaCommonNames.CLASS_VERSIONCOLLECTION,OdmaCommonNames.PROPERTY_VERSIONS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_LATEST, new OdmaStaticSystemPropertyInfoVersionCollectionLatest(getFilterable(OdmaCommonNames.CLASS_VERSIONCOLLECTION,OdmaCommonNames.PROPERTY_LATEST)));
        registerPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_RELEASED, new OdmaStaticSystemPropertyInfoVersionCollectionReleased(getFilterable(OdmaCommonNames.CLASS_VERSIONCOLLECTION,OdmaCommonNames.PROPERTY_RELEASED)));
        registerPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_INPROGRESS, new OdmaStaticSystemPropertyInfoVersionCollectionInProgress(getFilterable(OdmaCommonNames.CLASS_VERSIONCOLLECTION,OdmaCommonNames.PROPERTY_INPROGRESS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CONTAINER, OdmaCommonNames.PROPERTY_TITLE, new OdmaStaticSystemPropertyInfoContainerTitle(getFilterable(OdmaCommonNames.CLASS_CONTAINER,OdmaCommonNames.PROPERTY_TITLE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CONTAINER, OdmaCommonNames.PROPERTY_CONTAINEES, new OdmaStaticSystemPropertyInfoContainerContainees(getFilterable(OdmaCommonNames.CLASS_CONTAINER,OdmaCommonNames.PROPERTY_CONTAINEES)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CONTAINER, OdmaCommonNames.PROPERTY_ASSOCIATIONS, new OdmaStaticSystemPropertyInfoContainerAssociations(getFilterable(OdmaCommonNames.CLASS_CONTAINER,OdmaCommonNames.PROPERTY_ASSOCIATIONS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_FOLDER, OdmaCommonNames.PROPERTY_PARENT, new OdmaStaticSystemPropertyInfoFolderParent(getFilterable(OdmaCommonNames.CLASS_FOLDER,OdmaCommonNames.PROPERTY_PARENT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_FOLDER, OdmaCommonNames.PROPERTY_SUBFOLDERS, new OdmaStaticSystemPropertyInfoFolderSubFolders(getFilterable(OdmaCommonNames.CLASS_FOLDER,OdmaCommonNames.PROPERTY_SUBFOLDERS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CONTAINABLE, OdmaCommonNames.PROPERTY_CONTAINEDIN, new OdmaStaticSystemPropertyInfoContainableContainedIn(getFilterable(OdmaCommonNames.CLASS_CONTAINABLE,OdmaCommonNames.PROPERTY_CONTAINEDIN)));
        registerPropertyInfo(OdmaCommonNames.CLASS_CONTAINABLE, OdmaCommonNames.PROPERTY_CONTAINEDINASSOCIATIONS, new OdmaStaticSystemPropertyInfoContainableContainedInAssociations(getFilterable(OdmaCommonNames.CLASS_CONTAINABLE,OdmaCommonNames.PROPERTY_CONTAINEDINASSOCIATIONS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_ASSOCIATION, OdmaCommonNames.PROPERTY_NAME, new OdmaStaticSystemPropertyInfoAssociationName(getFilterable(OdmaCommonNames.CLASS_ASSOCIATION,OdmaCommonNames.PROPERTY_NAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_ASSOCIATION, OdmaCommonNames.PROPERTY_CONTAINER, new OdmaStaticSystemPropertyInfoAssociationContainer(getFilterable(OdmaCommonNames.CLASS_ASSOCIATION,OdmaCommonNames.PROPERTY_CONTAINER)));
        registerPropertyInfo(OdmaCommonNames.CLASS_ASSOCIATION, OdmaCommonNames.PROPERTY_CONTAINABLE, new OdmaStaticSystemPropertyInfoAssociationContainable(getFilterable(OdmaCommonNames.CLASS_ASSOCIATION,OdmaCommonNames.PROPERTY_CONTAINABLE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT, OdmaCommonNames.PROPERTY_COMPONENTS, new OdmaStaticSystemPropertyInfoCompositeDocumentComponents(getFilterable(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT,OdmaCommonNames.PROPERTY_COMPONENTS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT, OdmaCommonNames.PROPERTY_COMPONENTLINKS, new OdmaStaticSystemPropertyInfoCompositeDocumentComponentLinks(getFilterable(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT,OdmaCommonNames.PROPERTY_COMPONENTLINKS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_COMPONENTLINK, OdmaCommonNames.PROPERTY_PARENTCOMPOSITE, new OdmaStaticSystemPropertyInfoComponentLinkParentComposite(getFilterable(OdmaCommonNames.CLASS_COMPONENTLINK,OdmaCommonNames.PROPERTY_PARENTCOMPOSITE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_COMPONENTLINK, OdmaCommonNames.PROPERTY_COMPONENT, new OdmaStaticSystemPropertyInfoComponentLinkComponent(getFilterable(OdmaCommonNames.CLASS_COMPONENTLINK,OdmaCommonNames.PROPERTY_COMPONENT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_COMPONENTLINK, OdmaCommonNames.PROPERTY_COMPONENTORDER, new OdmaStaticSystemPropertyInfoComponentLinkComponentOrder(getFilterable(OdmaCommonNames.CLASS_COMPONENTLINK,OdmaCommonNames.PROPERTY_COMPONENTORDER)));
        registerPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDTITLE, new OdmaStaticSystemPropertyInfoLegalHoldHoldTitle(getFilterable(OdmaCommonNames.CLASS_LEGALHOLD,OdmaCommonNames.PROPERTY_HOLDTITLE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDDESCRIPTION, new OdmaStaticSystemPropertyInfoLegalHoldHoldDescription(getFilterable(OdmaCommonNames.CLASS_LEGALHOLD,OdmaCommonNames.PROPERTY_HOLDDESCRIPTION)));
        registerPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDOBJECTS, new OdmaStaticSystemPropertyInfoLegalHoldHoldObjects(getFilterable(OdmaCommonNames.CLASS_LEGALHOLD,OdmaCommonNames.PROPERTY_HOLDOBJECTS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDLINKS, new OdmaStaticSystemPropertyInfoLegalHoldHoldLinks(getFilterable(OdmaCommonNames.CLASS_LEGALHOLD,OdmaCommonNames.PROPERTY_HOLDLINKS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_HOLDLINK, OdmaCommonNames.PROPERTY_LEGALHOLD, new OdmaStaticSystemPropertyInfoHoldLinkLegalHold(getFilterable(OdmaCommonNames.CLASS_HOLDLINK,OdmaCommonNames.PROPERTY_LEGALHOLD)));
        registerPropertyInfo(OdmaCommonNames.CLASS_HOLDLINK, OdmaCommonNames.PROPERTY_HOLDOBJECT, new OdmaStaticSystemPropertyInfoHoldLinkHoldObject(getFilterable(OdmaCommonNames.CLASS_HOLDLINK,OdmaCommonNames.PROPERTY_HOLDOBJECT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_HOLDABLE, OdmaCommonNames.PROPERTY_APPLIEDLEGALHOLDS, new OdmaStaticSystemPropertyInfoHoldableAppliedLegalHolds(getFilterable(OdmaCommonNames.CLASS_HOLDABLE,OdmaCommonNames.PROPERTY_APPLIEDLEGALHOLDS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_HOLDABLE, OdmaCommonNames.PROPERTY_LEGALHOLDLINKS, new OdmaStaticSystemPropertyInfoHoldableLegalHoldLinks(getFilterable(OdmaCommonNames.CLASS_HOLDABLE,OdmaCommonNames.PROPERTY_LEGALHOLDLINKS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_NOTE, OdmaCommonNames.PROPERTY_NOTETEXT, new OdmaStaticSystemPropertyInfoNoteNoteText(getFilterable(OdmaCommonNames.CLASS_NOTE,OdmaCommonNames.PROPERTY_NOTETEXT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_NOTE, OdmaCommonNames.PROPERTY_NOTEORDER, new OdmaStaticSystemPropertyInfoNoteNoteOrder(getFilterable(OdmaCommonNames.CLASS_NOTE,OdmaCommonNames.PROPERTY_NOTEORDER)));
        registerPropertyInfo(OdmaCommonNames.CLASS_COMMENTABLE, OdmaCommonNames.PROPERTY_NOTES, new OdmaStaticSystemPropertyInfoCommentableNotes(getFilterable(OdmaCommonNames.CLASS_COMMENTABLE,OdmaCommonNames.PROPERTY_NOTES)));
        registerPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_ANNOTATEDCONTENT, new OdmaStaticSystemPropertyInfoAnnotationAnnotatedContent(getFilterable(OdmaCommonNames.CLASS_ANNOTATION,OdmaCommonNames.PROPERTY_ANNOTATEDCONTENT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_ANNOTATIONDATA, new OdmaStaticSystemPropertyInfoAnnotationAnnotationData(getFilterable(OdmaCommonNames.CLASS_ANNOTATION,OdmaCommonNames.PROPERTY_ANNOTATIONDATA)));
        registerPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_ANNOTATIONFORMAT, new OdmaStaticSystemPropertyInfoAnnotationAnnotationFormat(getFilterable(OdmaCommonNames.CLASS_ANNOTATION,OdmaCommonNames.PROPERTY_ANNOTATIONFORMAT)));
        registerPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_PORTABLEANNOTATION, new OdmaStaticSystemPropertyInfoAnnotationPortableAnnotation(getFilterable(OdmaCommonNames.CLASS_ANNOTATION,OdmaCommonNames.PROPERTY_PORTABLEANNOTATION)));
        registerPropertyInfo(OdmaCommonNames.CLASS_ANNOTATABLE, OdmaCommonNames.PROPERTY_ANNOTATIONS, new OdmaStaticSystemPropertyInfoAnnotatableAnnotations(getFilterable(OdmaCommonNames.CLASS_ANNOTATABLE,OdmaCommonNames.PROPERTY_ANNOTATIONS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_RENDITIONABLE, OdmaCommonNames.PROPERTY_RENDITIONS, new OdmaStaticSystemPropertyInfoRenditionableRenditions(getFilterable(OdmaCommonNames.CLASS_RENDITIONABLE,OdmaCommonNames.PROPERTY_RENDITIONS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONDATA, new OdmaStaticSystemPropertyInfoRenditionRenditionData(getFilterable(OdmaCommonNames.CLASS_RENDITION,OdmaCommonNames.PROPERTY_RENDITIONDATA)));
        registerPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONCONTENTTYPE, new OdmaStaticSystemPropertyInfoRenditionRenditionContentType(getFilterable(OdmaCommonNames.CLASS_RENDITION,OdmaCommonNames.PROPERTY_RENDITIONCONTENTTYPE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONNAME, new OdmaStaticSystemPropertyInfoRenditionRenditionName(getFilterable(OdmaCommonNames.CLASS_RENDITION,OdmaCommonNames.PROPERTY_RENDITIONNAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONONLINE, new OdmaStaticSystemPropertyInfoRenditionRenditionOnLine(getFilterable(OdmaCommonNames.CLASS_RENDITION,OdmaCommonNames.PROPERTY_RENDITIONONLINE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONFAILED, new OdmaStaticSystemPropertyInfoRenditionRenditionFailed(getFilterable(OdmaCommonNames.CLASS_RENDITION,OdmaCommonNames.PROPERTY_RENDITIONFAILED)));
        registerPropertyInfo(OdmaCommonNames.CLASS_EFFECTIVEACCESS, OdmaCommonNames.PROPERTY_READALLOWEDPRINCIPALS, new OdmaStaticSystemPropertyInfoEffectiveAccessReadAllowedPrincipals(getFilterable(OdmaCommonNames.CLASS_EFFECTIVEACCESS,OdmaCommonNames.PROPERTY_READALLOWEDPRINCIPALS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_EFFECTIVEACCESS, OdmaCommonNames.PROPERTY_READDENIEDPRINCIPALS, new OdmaStaticSystemPropertyInfoEffectiveAccessReadDeniedPrincipals(getFilterable(OdmaCommonNames.CLASS_EFFECTIVEACCESS,OdmaCommonNames.PROPERTY_READDENIEDPRINCIPALS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_TYPEBASEDACCESS, OdmaCommonNames.PROPERTY_INSTANCEREADALLOWEDPRINCIPALS, new OdmaStaticSystemPropertyInfoTypeBasedAccessInstanceReadAllowedPrincipals(getFilterable(OdmaCommonNames.CLASS_TYPEBASEDACCESS,OdmaCommonNames.PROPERTY_INSTANCEREADALLOWEDPRINCIPALS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_TYPEBASEDACCESS, OdmaCommonNames.PROPERTY_INSTANCEREADDENIEDPRINCIPALS, new OdmaStaticSystemPropertyInfoTypeBasedAccessInstanceReadDeniedPrincipals(getFilterable(OdmaCommonNames.CLASS_TYPEBASEDACCESS,OdmaCommonNames.PROPERTY_INSTANCEREADDENIEDPRINCIPALS)));
        registerPropertyInfo(OdmaCommonNames.CLASS_TYPEBASEDACCESS, OdmaCommonNames.PROPERTY_INSTANCEACCESSEVALUATIONMODE, new OdmaStaticSystemPropertyInfoTypeBasedAccessInstanceAccessEvaluationMode(getFilterable(OdmaCommonNames.CLASS_TYPEBASEDACCESS,OdmaCommonNames.PROPERTY_INSTANCEACCESSEVALUATIONMODE)));
        registerPropertyInfo(OdmaCommonNames.CLASS_SEARCHTEMPLATE, OdmaCommonNames.PROPERTY_SEARCHTEMPLATENAME, new OdmaStaticSystemPropertyInfoSearchTemplateSearchTemplateName(getFilterable(OdmaCommonNames.CLASS_SEARCHTEMPLATE,OdmaCommonNames.PROPERTY_SEARCHTEMPLATENAME)));
        registerPropertyInfo(OdmaCommonNames.CLASS_SEARCHTEMPLATE, OdmaCommonNames.PROPERTY_SEARCHTEMPLATEDESCRIPTION, new OdmaStaticSystemPropertyInfoSearchTemplateSearchTemplateDescription(getFilterable(OdmaCommonNames.CLASS_SEARCHTEMPLATE,OdmaCommonNames.PROPERTY_SEARCHTEMPLATEDESCRIPTION)));
        registerPropertyInfo(OdmaCommonNames.CLASS_SEARCHTEMPLATE, OdmaCommonNames.PROPERTY_PORTABLESEARCHTEMPLATE, new OdmaStaticSystemPropertyInfoSearchTemplatePortableSearchTemplate(getFilterable(OdmaCommonNames.CLASS_SEARCHTEMPLATE,OdmaCommonNames.PROPERTY_PORTABLESEARCHTEMPLATE)));

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_CLASS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_ASPECTS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_ID));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_GUID));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_REPOSITORY));
        ssc = new OdmaStaticSystemClassObject(null, getSubClasses(OdmaCommonNames.CLASS_OBJECT), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_OBJECT), getSearchable(OdmaCommonNames.CLASS_OBJECT), getFullTextSearchable(OdmaCommonNames.CLASS_OBJECT));
        classInfos.put(OdmaCommonNames.CLASS_OBJECT, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_NAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_NAMESPACE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_DISPLAYNAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SUPERCLASS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_INCLUDEDASPECTS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_DECLAREDPROPERTIES));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_PROPERTIES));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_ASPECT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_HIDDEN));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SYSTEM));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_RETRIEVABLE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SEARCHABLE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_FULLTEXTSEARCHABLE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SUBCLASSES));
        ssc = new OdmaStaticSystemClassClass(getClassInfo(OdmaCommonNames.CLASS_OBJECT), getSubClasses(OdmaCommonNames.CLASS_CLASS), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_CLASS), getSearchable(OdmaCommonNames.CLASS_CLASS), getFullTextSearchable(OdmaCommonNames.CLASS_CLASS));
        registerSubClass(OdmaCommonNames.CLASS_OBJECT, ssc);
        classInfos.put(OdmaCommonNames.CLASS_CLASS, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_NAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_NAMESPACE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_DISPLAYNAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_DATATYPE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_REFERENCECLASS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_MULTIVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_REQUIRED));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_READONLY));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_HIDDEN));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_SYSTEM));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_FILTERABLE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_CHOICES));
        ssc = new OdmaStaticSystemClassPropertyInfo(getClassInfo(OdmaCommonNames.CLASS_OBJECT), getSubClasses(OdmaCommonNames.CLASS_PROPERTYINFO), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_PROPERTYINFO), getSearchable(OdmaCommonNames.CLASS_PROPERTYINFO), getFullTextSearchable(OdmaCommonNames.CLASS_PROPERTYINFO));
        registerSubClass(OdmaCommonNames.CLASS_OBJECT, ssc);
        classInfos.put(OdmaCommonNames.CLASS_PROPERTYINFO, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_DISPLAYNAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_STRINGVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_INTEGERVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_SHORTVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_LONGVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_FLOATVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_DOUBLEVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_BOOLEANVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_DATETIMEVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_BINARYVALUE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_REFERENCEVALUE));
        ssc = new OdmaStaticSystemClassChoiceValue(getClassInfo(OdmaCommonNames.CLASS_OBJECT), getSubClasses(OdmaCommonNames.CLASS_CHOICEVALUE), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_CHOICEVALUE), getSearchable(OdmaCommonNames.CLASS_CHOICEVALUE), getFullTextSearchable(OdmaCommonNames.CLASS_CHOICEVALUE));
        registerSubClass(OdmaCommonNames.CLASS_OBJECT, ssc);
        classInfos.put(OdmaCommonNames.CLASS_CHOICEVALUE, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_REPOSITORYID));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_NAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_DISPLAYNAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTCLASS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTASPECTS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTFOLDER));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ALLLEGALHOLDS));
        ssc = new OdmaStaticSystemClassRepository(getClassInfo(OdmaCommonNames.CLASS_OBJECT), getSubClasses(OdmaCommonNames.CLASS_REPOSITORY), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_REPOSITORY), getSearchable(OdmaCommonNames.CLASS_REPOSITORY), getFullTextSearchable(OdmaCommonNames.CLASS_REPOSITORY));
        registerSubClass(OdmaCommonNames.CLASS_OBJECT, ssc);
        classInfos.put(OdmaCommonNames.CLASS_REPOSITORY, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_AUDITSTAMPED, OdmaCommonNames.PROPERTY_CREATEDAT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_AUDITSTAMPED, OdmaCommonNames.PROPERTY_CREATEDBY));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_AUDITSTAMPED, OdmaCommonNames.PROPERTY_LASTMODIFIEDAT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_AUDITSTAMPED, OdmaCommonNames.PROPERTY_LASTMODIFIEDBY));
        ssc = new OdmaStaticSystemClassAuditStamped(null, getSubClasses(OdmaCommonNames.CLASS_AUDITSTAMPED), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_AUDITSTAMPED), getSearchable(OdmaCommonNames.CLASS_AUDITSTAMPED), getFullTextSearchable(OdmaCommonNames.CLASS_AUDITSTAMPED));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_AUDITSTAMPED, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_TITLE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSION));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSIONCOLLECTION));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSIONINDEPENDENTID));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSIONINDEPENDENTGUID));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CONTENTELEMENTS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_COMBINEDCONTENTTYPE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_PRIMARYCONTENTELEMENT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CHECKEDOUT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CHECKEDOUTAT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CHECKEDOUTBY));
        ssc = new OdmaStaticSystemClassDocument(null, getSubClasses(OdmaCommonNames.CLASS_DOCUMENT), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_DOCUMENT), getSearchable(OdmaCommonNames.CLASS_DOCUMENT), getFullTextSearchable(OdmaCommonNames.CLASS_DOCUMENT));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_DOCUMENT, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CONTENTELEMENT, OdmaCommonNames.PROPERTY_CONTENTTYPE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CONTENTELEMENT, OdmaCommonNames.PROPERTY_POSITION));
        ssc = new OdmaStaticSystemClassContentElement(null, getSubClasses(OdmaCommonNames.CLASS_CONTENTELEMENT), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_CONTENTELEMENT), getSearchable(OdmaCommonNames.CLASS_CONTENTELEMENT), getFullTextSearchable(OdmaCommonNames.CLASS_CONTENTELEMENT));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_CONTENTELEMENT, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DATACONTENTELEMENT, OdmaCommonNames.PROPERTY_CONTENT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DATACONTENTELEMENT, OdmaCommonNames.PROPERTY_SIZE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_DATACONTENTELEMENT, OdmaCommonNames.PROPERTY_FILENAME));
        ssc = new OdmaStaticSystemClassDataContentElement(getClassInfo(OdmaCommonNames.CLASS_CONTENTELEMENT), getSubClasses(OdmaCommonNames.CLASS_DATACONTENTELEMENT), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_DATACONTENTELEMENT), getSearchable(OdmaCommonNames.CLASS_DATACONTENTELEMENT), getFullTextSearchable(OdmaCommonNames.CLASS_DATACONTENTELEMENT));
        registerSubClass(OdmaCommonNames.CLASS_CONTENTELEMENT, ssc);
        classInfos.put(OdmaCommonNames.CLASS_DATACONTENTELEMENT, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_REFERENCECONTENTELEMENT, OdmaCommonNames.PROPERTY_LOCATION));
        ssc = new OdmaStaticSystemClassReferenceContentElement(getClassInfo(OdmaCommonNames.CLASS_CONTENTELEMENT), getSubClasses(OdmaCommonNames.CLASS_REFERENCECONTENTELEMENT), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_REFERENCECONTENTELEMENT), getSearchable(OdmaCommonNames.CLASS_REFERENCECONTENTELEMENT), getFullTextSearchable(OdmaCommonNames.CLASS_REFERENCECONTENTELEMENT));
        registerSubClass(OdmaCommonNames.CLASS_CONTENTELEMENT, ssc);
        classInfos.put(OdmaCommonNames.CLASS_REFERENCECONTENTELEMENT, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_VERSIONS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_LATEST));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_RELEASED));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_INPROGRESS));
        ssc = new OdmaStaticSystemClassVersionCollection(null, getSubClasses(OdmaCommonNames.CLASS_VERSIONCOLLECTION), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_VERSIONCOLLECTION), getSearchable(OdmaCommonNames.CLASS_VERSIONCOLLECTION), getFullTextSearchable(OdmaCommonNames.CLASS_VERSIONCOLLECTION));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_VERSIONCOLLECTION, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CONTAINER, OdmaCommonNames.PROPERTY_TITLE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CONTAINER, OdmaCommonNames.PROPERTY_CONTAINEES));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CONTAINER, OdmaCommonNames.PROPERTY_ASSOCIATIONS));
        ssc = new OdmaStaticSystemClassContainer(null, getSubClasses(OdmaCommonNames.CLASS_CONTAINER), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_CONTAINER), getSearchable(OdmaCommonNames.CLASS_CONTAINER), getFullTextSearchable(OdmaCommonNames.CLASS_CONTAINER));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_CONTAINER, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_FOLDER, OdmaCommonNames.PROPERTY_PARENT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_FOLDER, OdmaCommonNames.PROPERTY_SUBFOLDERS));
        ssc = new OdmaStaticSystemClassFolder(getClassInfo(OdmaCommonNames.CLASS_CONTAINER), getSubClasses(OdmaCommonNames.CLASS_FOLDER), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_FOLDER), getSearchable(OdmaCommonNames.CLASS_FOLDER), getFullTextSearchable(OdmaCommonNames.CLASS_FOLDER));
        registerSubClass(OdmaCommonNames.CLASS_CONTAINER, ssc);
        classInfos.put(OdmaCommonNames.CLASS_FOLDER, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CONTAINABLE, OdmaCommonNames.PROPERTY_CONTAINEDIN));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_CONTAINABLE, OdmaCommonNames.PROPERTY_CONTAINEDINASSOCIATIONS));
        ssc = new OdmaStaticSystemClassContainable(null, getSubClasses(OdmaCommonNames.CLASS_CONTAINABLE), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_CONTAINABLE), getSearchable(OdmaCommonNames.CLASS_CONTAINABLE), getFullTextSearchable(OdmaCommonNames.CLASS_CONTAINABLE));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_CONTAINABLE, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_ASSOCIATION, OdmaCommonNames.PROPERTY_NAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_ASSOCIATION, OdmaCommonNames.PROPERTY_CONTAINER));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_ASSOCIATION, OdmaCommonNames.PROPERTY_CONTAINABLE));
        ssc = new OdmaStaticSystemClassAssociation(null, getSubClasses(OdmaCommonNames.CLASS_ASSOCIATION), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_ASSOCIATION), getSearchable(OdmaCommonNames.CLASS_ASSOCIATION), getFullTextSearchable(OdmaCommonNames.CLASS_ASSOCIATION));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_ASSOCIATION, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT, OdmaCommonNames.PROPERTY_COMPONENTS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT, OdmaCommonNames.PROPERTY_COMPONENTLINKS));
        ssc = new OdmaStaticSystemClassCompositeDocument(getClassInfo(OdmaCommonNames.CLASS_DOCUMENT), getSubClasses(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT), getSearchable(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT), getFullTextSearchable(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT));
        registerSubClass(OdmaCommonNames.CLASS_DOCUMENT, ssc);
        classInfos.put(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_COMPONENTLINK, OdmaCommonNames.PROPERTY_PARENTCOMPOSITE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_COMPONENTLINK, OdmaCommonNames.PROPERTY_COMPONENT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_COMPONENTLINK, OdmaCommonNames.PROPERTY_COMPONENTORDER));
        ssc = new OdmaStaticSystemClassComponentLink(null, getSubClasses(OdmaCommonNames.CLASS_COMPONENTLINK), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_COMPONENTLINK), getSearchable(OdmaCommonNames.CLASS_COMPONENTLINK), getFullTextSearchable(OdmaCommonNames.CLASS_COMPONENTLINK));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_COMPONENTLINK, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDTITLE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDDESCRIPTION));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDOBJECTS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDLINKS));
        ssc = new OdmaStaticSystemClassLegalHold(null, getSubClasses(OdmaCommonNames.CLASS_LEGALHOLD), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_LEGALHOLD), getSearchable(OdmaCommonNames.CLASS_LEGALHOLD), getFullTextSearchable(OdmaCommonNames.CLASS_LEGALHOLD));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_LEGALHOLD, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_HOLDLINK, OdmaCommonNames.PROPERTY_LEGALHOLD));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_HOLDLINK, OdmaCommonNames.PROPERTY_HOLDOBJECT));
        ssc = new OdmaStaticSystemClassHoldLink(null, getSubClasses(OdmaCommonNames.CLASS_HOLDLINK), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_HOLDLINK), getSearchable(OdmaCommonNames.CLASS_HOLDLINK), getFullTextSearchable(OdmaCommonNames.CLASS_HOLDLINK));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_HOLDLINK, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_HOLDABLE, OdmaCommonNames.PROPERTY_APPLIEDLEGALHOLDS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_HOLDABLE, OdmaCommonNames.PROPERTY_LEGALHOLDLINKS));
        ssc = new OdmaStaticSystemClassHoldable(null, getSubClasses(OdmaCommonNames.CLASS_HOLDABLE), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_HOLDABLE), getSearchable(OdmaCommonNames.CLASS_HOLDABLE), getFullTextSearchable(OdmaCommonNames.CLASS_HOLDABLE));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_HOLDABLE, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_NOTE, OdmaCommonNames.PROPERTY_NOTETEXT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_NOTE, OdmaCommonNames.PROPERTY_NOTEORDER));
        ssc = new OdmaStaticSystemClassNote(null, getSubClasses(OdmaCommonNames.CLASS_NOTE), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_NOTE), getSearchable(OdmaCommonNames.CLASS_NOTE), getFullTextSearchable(OdmaCommonNames.CLASS_NOTE));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_NOTE, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_COMMENTABLE, OdmaCommonNames.PROPERTY_NOTES));
        ssc = new OdmaStaticSystemClassCommentable(null, getSubClasses(OdmaCommonNames.CLASS_COMMENTABLE), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_COMMENTABLE), getSearchable(OdmaCommonNames.CLASS_COMMENTABLE), getFullTextSearchable(OdmaCommonNames.CLASS_COMMENTABLE));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_COMMENTABLE, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_ANNOTATEDCONTENT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_ANNOTATIONDATA));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_ANNOTATIONFORMAT));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_PORTABLEANNOTATION));
        ssc = new OdmaStaticSystemClassAnnotation(null, getSubClasses(OdmaCommonNames.CLASS_ANNOTATION), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_ANNOTATION), getSearchable(OdmaCommonNames.CLASS_ANNOTATION), getFullTextSearchable(OdmaCommonNames.CLASS_ANNOTATION));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_ANNOTATION, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_ANNOTATABLE, OdmaCommonNames.PROPERTY_ANNOTATIONS));
        ssc = new OdmaStaticSystemClassAnnotatable(null, getSubClasses(OdmaCommonNames.CLASS_ANNOTATABLE), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_ANNOTATABLE), getSearchable(OdmaCommonNames.CLASS_ANNOTATABLE), getFullTextSearchable(OdmaCommonNames.CLASS_ANNOTATABLE));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_ANNOTATABLE, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_RENDITIONABLE, OdmaCommonNames.PROPERTY_RENDITIONS));
        ssc = new OdmaStaticSystemClassRenditionable(null, getSubClasses(OdmaCommonNames.CLASS_RENDITIONABLE), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_RENDITIONABLE), getSearchable(OdmaCommonNames.CLASS_RENDITIONABLE), getFullTextSearchable(OdmaCommonNames.CLASS_RENDITIONABLE));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_RENDITIONABLE, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONDATA));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONCONTENTTYPE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONNAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONONLINE));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_RENDITION, OdmaCommonNames.PROPERTY_RENDITIONFAILED));
        ssc = new OdmaStaticSystemClassRendition(null, getSubClasses(OdmaCommonNames.CLASS_RENDITION), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_RENDITION), getSearchable(OdmaCommonNames.CLASS_RENDITION), getFullTextSearchable(OdmaCommonNames.CLASS_RENDITION));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_RENDITION, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_EFFECTIVEACCESS, OdmaCommonNames.PROPERTY_READALLOWEDPRINCIPALS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_EFFECTIVEACCESS, OdmaCommonNames.PROPERTY_READDENIEDPRINCIPALS));
        ssc = new OdmaStaticSystemClassEffectiveAccess(null, getSubClasses(OdmaCommonNames.CLASS_EFFECTIVEACCESS), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_EFFECTIVEACCESS), getSearchable(OdmaCommonNames.CLASS_EFFECTIVEACCESS), getFullTextSearchable(OdmaCommonNames.CLASS_EFFECTIVEACCESS));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_EFFECTIVEACCESS, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_TYPEBASEDACCESS, OdmaCommonNames.PROPERTY_INSTANCEREADALLOWEDPRINCIPALS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_TYPEBASEDACCESS, OdmaCommonNames.PROPERTY_INSTANCEREADDENIEDPRINCIPALS));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_TYPEBASEDACCESS, OdmaCommonNames.PROPERTY_INSTANCEACCESSEVALUATIONMODE));
        ssc = new OdmaStaticSystemClassTypeBasedAccess(null, getSubClasses(OdmaCommonNames.CLASS_TYPEBASEDACCESS), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_TYPEBASEDACCESS), getSearchable(OdmaCommonNames.CLASS_TYPEBASEDACCESS), getFullTextSearchable(OdmaCommonNames.CLASS_TYPEBASEDACCESS));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_TYPEBASEDACCESS, ssc);

        declaredAspects = new ArrayList<OdmaClass>();
        declaredProperties = new ArrayList<OdmaPropertyInfo>();
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_SEARCHTEMPLATE, OdmaCommonNames.PROPERTY_SEARCHTEMPLATENAME));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_SEARCHTEMPLATE, OdmaCommonNames.PROPERTY_SEARCHTEMPLATEDESCRIPTION));
        declaredProperties.add(getPropertyInfo(OdmaCommonNames.CLASS_SEARCHTEMPLATE, OdmaCommonNames.PROPERTY_PORTABLESEARCHTEMPLATE));
        ssc = new OdmaStaticSystemClassSearchTemplate(null, getSubClasses(OdmaCommonNames.CLASS_SEARCHTEMPLATE), Collections.unmodifiableList(declaredAspects), Collections.unmodifiableList(declaredProperties), getRetrievable(OdmaCommonNames.CLASS_SEARCHTEMPLATE), getSearchable(OdmaCommonNames.CLASS_SEARCHTEMPLATE), getFullTextSearchable(OdmaCommonNames.CLASS_SEARCHTEMPLATE));
        registerRootAspect(ssc);
        classInfos.put(OdmaCommonNames.CLASS_SEARCHTEMPLATE, ssc);

        OdmaClass propertyInfoClass = getClassInfo(OdmaCommonNames.CLASS_PROPERTYINFO);
        Iterator<OdmaStaticSystemPropertyInfo> itPropertyInfos = propertyInfos.values().iterator();
        while(itPropertyInfos.hasNext())
        {
            OdmaStaticSystemPropertyInfo pi = itPropertyInfos.next();
            pi.patchClass(propertyInfoClass);
        }
        OdmaClass classClass = getClassInfo(OdmaCommonNames.CLASS_CLASS);
        Iterator<OdmaStaticSystemClass> itClassInfos = classInfos.values().iterator();
        while(itClassInfos.hasNext())
        {
            OdmaStaticSystemClass ci = itClassInfos.next();
            ci.patchClass(classClass);
        }

        getPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_CLASS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CLASS));
        getPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_ASPECTS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CLASS));
        getPropertyInfo(OdmaCommonNames.CLASS_OBJECT, OdmaCommonNames.PROPERTY_REPOSITORY).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_REPOSITORY));
        getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SUPERCLASS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CLASS));
        getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_INCLUDEDASPECTS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CLASS));
        getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_DECLAREDPROPERTIES).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_PROPERTYINFO));
        getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_PROPERTIES).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_PROPERTYINFO));
        getPropertyInfo(OdmaCommonNames.CLASS_CLASS, OdmaCommonNames.PROPERTY_SUBCLASSES).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CLASS));
        getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_REFERENCECLASS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CLASS));
        getPropertyInfo(OdmaCommonNames.CLASS_PROPERTYINFO, OdmaCommonNames.PROPERTY_CHOICES).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CHOICEVALUE));
        getPropertyInfo(OdmaCommonNames.CLASS_CHOICEVALUE, OdmaCommonNames.PROPERTY_REFERENCEVALUE).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_OBJECT));
        getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTCLASS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CLASS));
        getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTASPECTS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CLASS));
        getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ROOTFOLDER).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_FOLDER));
        getPropertyInfo(OdmaCommonNames.CLASS_REPOSITORY, OdmaCommonNames.PROPERTY_ALLLEGALHOLDS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_LEGALHOLD));
        getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_VERSIONCOLLECTION).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION));
        getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_CONTENTELEMENTS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CONTENTELEMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_DOCUMENT, OdmaCommonNames.PROPERTY_PRIMARYCONTENTELEMENT).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CONTENTELEMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_VERSIONS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_DOCUMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_LATEST).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_DOCUMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_RELEASED).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_DOCUMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_VERSIONCOLLECTION, OdmaCommonNames.PROPERTY_INPROGRESS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_DOCUMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_CONTAINER, OdmaCommonNames.PROPERTY_CONTAINEES).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CONTAINABLE));
        getPropertyInfo(OdmaCommonNames.CLASS_CONTAINER, OdmaCommonNames.PROPERTY_ASSOCIATIONS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_ASSOCIATION));
        getPropertyInfo(OdmaCommonNames.CLASS_FOLDER, OdmaCommonNames.PROPERTY_PARENT).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_FOLDER));
        getPropertyInfo(OdmaCommonNames.CLASS_FOLDER, OdmaCommonNames.PROPERTY_SUBFOLDERS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_FOLDER));
        getPropertyInfo(OdmaCommonNames.CLASS_CONTAINABLE, OdmaCommonNames.PROPERTY_CONTAINEDIN).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CONTAINER));
        getPropertyInfo(OdmaCommonNames.CLASS_CONTAINABLE, OdmaCommonNames.PROPERTY_CONTAINEDINASSOCIATIONS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_ASSOCIATION));
        getPropertyInfo(OdmaCommonNames.CLASS_ASSOCIATION, OdmaCommonNames.PROPERTY_CONTAINER).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CONTAINER));
        getPropertyInfo(OdmaCommonNames.CLASS_ASSOCIATION, OdmaCommonNames.PROPERTY_CONTAINABLE).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CONTAINABLE));
        getPropertyInfo(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT, OdmaCommonNames.PROPERTY_COMPONENTS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_DOCUMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT, OdmaCommonNames.PROPERTY_COMPONENTLINKS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_COMPONENTLINK));
        getPropertyInfo(OdmaCommonNames.CLASS_COMPONENTLINK, OdmaCommonNames.PROPERTY_PARENTCOMPOSITE).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_COMPOSITEDOCUMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_COMPONENTLINK, OdmaCommonNames.PROPERTY_COMPONENT).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_DOCUMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDOBJECTS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_HOLDABLE));
        getPropertyInfo(OdmaCommonNames.CLASS_LEGALHOLD, OdmaCommonNames.PROPERTY_HOLDLINKS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_HOLDLINK));
        getPropertyInfo(OdmaCommonNames.CLASS_HOLDLINK, OdmaCommonNames.PROPERTY_LEGALHOLD).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_LEGALHOLD));
        getPropertyInfo(OdmaCommonNames.CLASS_HOLDLINK, OdmaCommonNames.PROPERTY_HOLDOBJECT).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_HOLDABLE));
        getPropertyInfo(OdmaCommonNames.CLASS_HOLDABLE, OdmaCommonNames.PROPERTY_APPLIEDLEGALHOLDS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_LEGALHOLD));
        getPropertyInfo(OdmaCommonNames.CLASS_HOLDABLE, OdmaCommonNames.PROPERTY_LEGALHOLDLINKS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_HOLDLINK));
        getPropertyInfo(OdmaCommonNames.CLASS_COMMENTABLE, OdmaCommonNames.PROPERTY_NOTES).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_NOTE));
        getPropertyInfo(OdmaCommonNames.CLASS_ANNOTATION, OdmaCommonNames.PROPERTY_ANNOTATEDCONTENT).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_CONTENTELEMENT));
        getPropertyInfo(OdmaCommonNames.CLASS_ANNOTATABLE, OdmaCommonNames.PROPERTY_ANNOTATIONS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_ANNOTATION));
        getPropertyInfo(OdmaCommonNames.CLASS_RENDITIONABLE, OdmaCommonNames.PROPERTY_RENDITIONS).patchReferenceClass(getClassInfo(OdmaCommonNames.CLASS_RENDITION));
    }

}
