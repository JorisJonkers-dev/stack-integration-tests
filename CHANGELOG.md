# Changelog

## [0.5.5](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.5.4...v0.5.5) (2027-01-01)


### Bug Fixes

* **deps:** update dependency org.postgresql:postgresql to v42.7.12 [security] ([#60](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/60)) ([d8cbc18](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/d8cbc18e30b537fe5c3e899e007a83180c42834f))
* **deps:** update minor and patch dependencies ([#63](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/63)) ([d9ba41a](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/d9ba41af44445ad5edb98f519d61cd8d3eaae846))

## [0.5.4](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.5.3...v0.5.4) (2026-11-20)


### Bug Fixes

* **ci:** cancel superseded runs and skip label events ([#47](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/47)) ([9105197](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/910519711369d4edb2580489d91c52ded7a49b78))

## [0.5.3](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.5.2...v0.5.3) (2026-11-19)


### Bug Fixes

* **deps:** point lockfile tarballs at the public registry ([#50](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/50)) ([f397418](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/f3974180e2aaf65288b69ebbd031a426ba52bea7))

## [0.5.2](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.5.1...v0.5.2) (2026-11-12)


### Bug Fixes

* **deps:** update minor and patch dependencies ([#31](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/31)) ([2f0f2ff](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/2f0f2ff174340bccbfeb8e983788bb516361e52b))
* **hygiene:** never cancel a run of the required hygiene checks ([#46](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/46)) ([d967a1b](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/d967a1b8316f74c8d9abb81fab14cc1c82107dd7))

## [0.5.1](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.5.0...v0.5.1) (2026-11-10)


### Bug Fixes

* **deps:** pin dependency js-yaml to 4.3.1 ([#24](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/24)) ([3ed401d](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/3ed401d33b2db87d86066f39298be4c7e8d208d8))

## [0.5.0](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.4.1...v0.5.0) (2026-10-20)


### Features

* **acceptance-runner:** add the knowledge acceptance runner ([#22](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/22)) ([9f81a4e](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/9f81a4ec49422f7d3d9a68f2d08387d327148b5b))

## [0.4.1](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.4.0...v0.4.1) (2026-08-27)


### Bug Fixes

* **ci:** fail System Tests when no image pins are supplied ([#15](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/15)) ([2f75bf0](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/2f75bf0e587e855e92b892e769ddaa048e6c39c0))
* **deps:** bump js-yaml to 4.3.1 for GHSA-5p4m-2wfm-xmqj ([#16](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/16)) ([6705472](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/6705472eff0343121350896e47a6cae3321e7772))

## [0.4.0](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.3.0...v0.4.0) (2026-07-08)


### Features

* T2 full-system harness — deploy composed candidate, then test ([#11](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/11)) ([4c4ae81](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/4c4ae8195e29c5a62bc123cdbf7c877e60b6b1fa))


### Bug Fixes

* pin harness repository in cross-repo checkouts ([#13](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/13)) ([3ccaab5](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/3ccaab523e9b147e84153a4a54836d5a16d8079d))

## [0.3.0](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.2.0...v0.3.0) (2026-06-29)


### Features

* consume public system test harness ([#5](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/5)) ([6a80b6f](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/6a80b6f2811af5a6430a5adb62cfcf9b920da866))

## [0.2.0](https://github.com/JorisJonkers-dev/stack-integration-tests/compare/v0.1.0...v0.2.0) (2026-06-28)


### Features

* adopt published gradle-conventions plugins ([#627](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/627)) ([f5c6908](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/f5c6908a8d9ad5aeba409e174c2bd75bffe67cdf))
* cut over to ExtraToast/agents published images ([#657](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/657)) ([48885e3](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/48885e34d32005d8e8950f267c078205635983bf))
* fix OAuth2 session auth, enforce 2FA, expand testing ([#40](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/40)) ([9820a6f](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/9820a6f401d9030cc3c6b14c6700c6a26be30972))
* RBAC for services, admin API, and app-ui dashboard ([#35](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/35)) ([f29359a](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/f29359a3aa77fbb8bf7a46cdade9b61d4c8a3d0b))
* stand up stack integration test harness ([#1](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/1)) ([b7d3d9a](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/b7d3d9a45d596f9e0bcf489cdfb91c4af75e83c0))


### Bug Fixes

* **app-ui:** repair account page + add My Apps nav + polish admin ([#170](https://github.com/JorisJonkers-dev/stack-integration-tests/issues/170)) ([1a22146](https://github.com/JorisJonkers-dev/stack-integration-tests/commit/1a221460dad15601c847d2e5829e27cf822ec842))

## 0.1.0

Initial imported baseline.
