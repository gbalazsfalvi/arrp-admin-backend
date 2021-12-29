package com.arenim.project.translator.springboot;

import com.fasterxml.jackson.databind.JsonNode;

class JsonNodeWrapper{

    public JsonNode node;
    public String prefix;

    public JsonNodeWrapper(JsonNode node, String prefix){
        this.node = node;
        this.prefix = prefix;
    }



}
