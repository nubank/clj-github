(defproject dev.nubank/clj-github "0.10.0"
  :description "A Clojure library for interacting with the github developer API"
  :url "https://github.com/nubank/clj-github"
  :license {:name "EPL-2.0 OR GPL-2.0-or-later WITH Classpath-exception-2.0"
            :url "https://www.eclipse.org/legal/epl-2.0/"}

  :repositories [["publish" {:url "https://clojars.org/repo"
                             :username :env/clojars_username
                             :password :env/clojars_passwd
                             :sign-releases false}]]

  :plugins [[lein-cljfmt "0.9.2"]
            [lein-nsorg "0.3.0"]
            [lein-ancient "1.0.0"]]

  ;; Using managed-dependencies to solve conflicts between dependencies
  :managed-dependencies [[com.fasterxml.jackson.core/jackson-annotations "2.23"]
                         [com.fasterxml.jackson.core/jackson-core "2.23.0"]
                         [com.fasterxml.jackson.core/jackson-databind "2.23.0"]
                         [com.fasterxml.jackson.dataformat/jackson-dataformat-cbor "2.23.0"]
                         [com.fasterxml.jackson.dataformat/jackson-dataformat-smile "2.23.0"]
                         [commons-io "2.22.0"]
                         [commons-codec "1.23.0"]]

  :dependencies [[org.clojure/clojure "1.12.7"]
                 [cheshire "6.2.1"]
                 [http-kit "2.8.1"]
                 [nubank/clj-github-app "0.4.0"]
                 [clj-commons/fs "1.6.312"]
                 [ring/ring-codec "1.3.0"]
                 ; Optional dependency used by clj-github.token/hub-config
                 [clj-commons/clj-yaml "1.0.30" :scope "provided"]
                 ; Dependencies required by clj-github.test-helpers and clj-github.state-flow-helper.
                 ; Must be provided by the user (typically only used in tests)
                 [http-kit.fake "0.2.2" :scope "provided"]
                 [nubank/state-flow "5.20.2-beta.3" :scope "provided"]
                 [dev.nubank/clj-github-mock "0.5.0" :scope "provided"]]

  :cljfmt {:indents {flow       [[:block 1]]
                     assoc-some [[:block 0]]}}

  :profiles {:dev {:plugins [[lein-project-version "0.1.0"]]
                   :dependencies [[ch.qos.logback/logback-classic "1.6.8"]
                                  [nubank/matcher-combinators "3.11.0"]]}}

  :aliases {"coverage" ["cloverage" "-s" "coverage"]
            "lint"     ["do" ["cljfmt" "check"] ["nsorg"]]
            "lint-fix" ["do" ["cljfmt" "fix"] ["nsorg" "--replace"]]
            "loc"      ["vanity"]}

  :min-lein-version "2.4.2"
  :resource-paths ["resources"]
  :test-paths ["test/"])
