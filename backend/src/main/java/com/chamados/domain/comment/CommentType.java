package com.chamados.domain.comment;

public enum CommentType {
    /** Message written by a client, technician or admin. */
    USER_MESSAGE,
    /** Automatically generated entry (e.g. status change) - author fields are null. */
    SYSTEM_EVENT
}
