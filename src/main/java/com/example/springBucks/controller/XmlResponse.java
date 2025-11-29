package com.example.springBucks.controller;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.Data;

import java.util.List;

@Data
@JacksonXmlRootElement(localName = "response")
public class XmlResponse<T> {
    private long total;          // 总记录数
    private int pages;           // 总页数
    private List<T> dataList;        // 数据列表
    private T data;        // 数据
}
