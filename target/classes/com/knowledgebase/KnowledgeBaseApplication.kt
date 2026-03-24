package com.knowledgebase

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication

@SpringBootApplication
class KnowledgeBaseApplication

fun main(args: Array<String>) {
    SpringApplication.run(KnowledgeBaseApplication::class.java, *args)
}