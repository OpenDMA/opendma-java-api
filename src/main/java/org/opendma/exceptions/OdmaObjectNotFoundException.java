package org.opendma.exceptions;

import org.opendma.api.OdmaId;

/**
 * Thrown when an OpenDMA implementation is unable to locate the requested object.
 */
public class OdmaObjectNotFoundException extends OdmaException {

    private static final long serialVersionUID = 3730730647471169916L;

    /**
     * Constructs a new OdmaObjectNotFoundException indicating that a repository
     * cannot be found.
     *
     * @param repositoryId the unique identifier of the repository that was not found
     */
    public OdmaObjectNotFoundException(OdmaId repositoryId) {
        super("Repository not found: `"+repositoryId+"`");
    }

    /**
     * Constructs a new OdmaObjectNotFoundException indicating that an object
     * cannot be found within a repository.
     *
     * @param repositoryId the unique identifier of the existing repository
     * @param objectId the unique identifier of the object that was not found
     */
    public OdmaObjectNotFoundException(OdmaId repositoryId, OdmaId objectId) {
        super("Object `"+objectId+"` not found in repository `"+repositoryId+"`");
    }

    /**
     * Constructs a new OdmaObjectNotFoundException with the specified detail message.
     *
     * @param message the detail message.
     */
    public OdmaObjectNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructs a new OdmaObjectNotFoundException with the specified detail message and cause.
     *
     * @param message the detail message.
     * @param cause the cause.
     */
    public OdmaObjectNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructs a new OdmaObjectNotFoundException with the specified cause.
     *
     * @param cause the cause.
     */
    public OdmaObjectNotFoundException(Throwable cause) {
        super(cause);
    }

}
