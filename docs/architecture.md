# Navigation

- Screen — A detailed set of information for the application to show. Contains all metadata required to display.
- Route — A specific name of a Screen available to the public API.
- Tab — The top level Composable displayed by a given Screen

# Settings

Settings screens are a bit over-architected right now:

For UI:
Global SettingsTab -> ComponentSettingsCard (state as lifecycle) -> ComponentSettingsViewModel.Factory -> ComponentSettingsViewModel
For Storage:
ComponentSettingsRepository -> SettingsManagerManager -> context.preferencesDataStore


# Module Graph

```mermaid
%%{
  init: {
    'theme': 'neutral'
  }
}%%

graph LR
  :app["app"]
  :components["components"]
  :coreinfra["coreinfra"]
  :coreinfra["coreinfra"]
  :components["components"]
  :app["app"]
  :coreinfra["coreinfra"]
  subgraph :features
    subgraph :coreintrospection
      :features:coreintrospection:api["api"]
      :features:coreintrospection:impl["impl"]
      :features:coreintrospection:impl["impl"]
      :features:coreintrospection:api["api"]
      :features:coreintrospection:api["api"]
    end
    subgraph :debug
      :features:debug:api["api"]
      :features:debug:impl["impl"]
      :features:debug:impl["impl"]
      :features:debug:api["api"]
      :features:debug:api["api"]
      :features:debug:impl["impl"]
    end
    subgraph :homescreen
      :features:homescreen:api["api"]
      :features:homescreen:impl["impl"]
      :features:homescreen:api["api"]
      :features:homescreen:impl["impl"]
      :features:homescreen:impl["impl"]
      :features:homescreen:api["api"]
    end
    subgraph :recorder
      :features:recorder:api["api"]
      :features:recorder:impl["impl"]
      :features:recorder:impl["impl"]
      :features:recorder:api["api"]
      :features:recorder:api["api"]
      :features:recorder:impl["impl"]
      :features:recorder:api["api"]
    end
    subgraph :spectrogram
      :features:spectrogram:api["api"]
      :features:spectrogram:impl["impl"]
      :features:spectrogram:api["api"]
      :features:spectrogram:api["api"]
      :features:spectrogram:impl["impl"]
      :features:spectrogram:impl["impl"]
      :features:spectrogram:api["api"]
    end
  end

  : --> :app
  : --> :components
  : --> :coreinfra
  : --> :features:coreintrospection:api
  : --> :features:coreintrospection:impl
  : --> :features:debug:api
  : --> :features:debug:impl
  : --> :features:homescreen:api
  : --> :features:homescreen:impl
  : --> :features:recorder:api
  : --> :features:recorder:impl
  : --> :features:spectrogram:api
  : --> :features:spectrogram:impl
  :features:debug:impl --> :coreinfra
  :features:debug:impl --> :components
  :features:debug:impl --> :features:debug:api
  :features:coreintrospection:impl --> :coreinfra
  :features:coreintrospection:impl --> :features:coreintrospection:api
  :features:spectrogram:api --> :coreinfra
  :features:debug:api --> :coreinfra
  :features:recorder:impl --> :coreinfra
  :features:recorder:impl --> :features:recorder:api
  :app --> :components
  :app --> :coreinfra
  :app --> :features:debug:api
  :app --> :features:debug:impl
  :app --> :features:homescreen:api
  :app --> :features:homescreen:impl
  :app --> :features:recorder:api
  :app --> :features:recorder:impl
  :app --> :features:spectrogram:api
  :app --> :features:spectrogram:impl
  :features:homescreen:impl --> :coreinfra
  :features:homescreen:impl --> :features:homescreen:api
  :features:homescreen:impl --> :features:spectrogram:api
  :features:spectrogram:impl --> :coreinfra
  :features:spectrogram:impl --> :features:spectrogram:api
  :features:coreintrospection:api --> :coreinfra
  :features:recorder:api --> :coreinfra
  :features:homescreen:api --> :coreinfra

classDef unknown fill:#676767,stroke:#fff,stroke-width:2px,color:#fff;
classDef android-application fill:#2C4162,stroke:#fff,stroke-width:2px,color:#fff;
classDef android-library fill:#3BD482,stroke:#fff,stroke-width:2px,color:#fff;
class : unknown
class :app android-application
class :components android-library
class :coreinfra android-library
class :features:coreintrospection:api android-library
class :features:coreintrospection:impl android-library
class :features:debug:api android-library
class :features:debug:impl android-library
class :features:homescreen:api android-library
class :features:homescreen:impl android-library
class :features:recorder:api android-library
class :features:recorder:impl android-library
class :features:spectrogram:api android-library
class :features:spectrogram:impl android-library

```