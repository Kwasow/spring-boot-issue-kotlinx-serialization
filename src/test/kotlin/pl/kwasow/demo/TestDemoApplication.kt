package pl.kwasow.demo

import org.springframework.boot.fromApplication


fun main(args: Array<String>) {
	fromApplication<DemoApplication>().with().run(*args)
}
