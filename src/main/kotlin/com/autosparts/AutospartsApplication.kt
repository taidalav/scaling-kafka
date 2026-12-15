package com.autosparts

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.kafka.annotation.EnableKafka

@SpringBootApplication
@EnableJpaRepositories(basePackages = ["com.autosparts.repository.jpa"])
@EnableKafka
class AutospartsApplication

fun main(args: Array<String>) {
    runApplication<AutospartsApplication>(*args)
}
