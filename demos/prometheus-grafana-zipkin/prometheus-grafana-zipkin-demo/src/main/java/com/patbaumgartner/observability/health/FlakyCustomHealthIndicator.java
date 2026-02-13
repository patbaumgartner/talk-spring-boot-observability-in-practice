package com.patbaumgartner.observability.health;

import java.util.Random;

import org.springframework.boot.health.contributor.AbstractHealthIndicator;
import org.springframework.boot.health.contributor.Health;
import org.springframework.stereotype.Component;

@Component
public class FlakyCustomHealthIndicator extends AbstractHealthIndicator {

	private Random random = new Random();

	@Override
	protected void doHealthCheck(Health.Builder builder) throws Exception {
		switch (random.nextInt(3)) {
			case 1:
				builder.up();
				break;
			case 2:
				builder.down();
				break;
			case 3:
				builder.outOfService();
				break;
			default:
				builder.unknown();
				break;
		}
		builder.withDetail("message", "Hello from FlakyCustomHealthIndicator");
	}

}
