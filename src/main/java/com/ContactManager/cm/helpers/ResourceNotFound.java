package com.ContactManager.cm.helpers;

public class ResourceNotFound extends RuntimeException{
    public ResourceNotFound(String msg)
    {
        super(msg);
    }
    public ResourceNotFound()
    {
        super("resource not found");
    }
}
