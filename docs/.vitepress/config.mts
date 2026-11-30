import { readFileSync } from 'node:fs'
import { defineConfig } from 'vitepress'

// Read the app version from the root package.json so the nav label never goes stale.
const { version } = JSON.parse(
  readFileSync(new URL('../../package.json', import.meta.url), 'utf-8')
)

const siteUrl = 'https://testrium.github.io/testrium/'
const ogTitle = 'Testrium — Open-source test case management'
const ogDescription = 'A free, self-hosted TestRail alternative for QA teams. Test cases, runs, reports, Jira, Slack/Teams and an automation API — up with one docker compose command.'

export default defineConfig({
  title: 'Testrium',
  description: 'Open-source, self-hosted test case management for QA teams. A free TestRail alternative.',
  base: '/testrium/',
  ignoreDeadLinks: [/^http:\/\/localhost/],

  head: [
    ['link', { rel: 'icon', href: '/testrium/favicon.ico', sizes: 'any' }],
    ['link', { rel: 'icon', type: 'image/png', href: '/testrium/logo.png' }],
    ['link', { rel: 'apple-touch-icon', href: '/testrium/apple-touch-icon.png' }],
    ['meta', { name: 'theme-color', content: '#4f46e5' }],
    ['meta', { property: 'og:type', content: 'website' }],
    ['meta', { property: 'og:site_name', content: 'Testrium' }],
    ['meta', { property: 'og:url', content: siteUrl }],
    ['meta', { property: 'og:title', content: ogTitle }],
    ['meta', { property: 'og:description', content: ogDescription }],
    ['meta', { property: 'og:image', content: `${siteUrl}og-image.jpg` }],
    ['meta', { property: 'og:image:width', content: '1280' }],
    ['meta', { property: 'og:image:height', content: '640' }],
    ['meta', { name: 'twitter:card', content: 'summary_large_image' }],
    ['meta', { name: 'twitter:title', content: ogTitle }],
    ['meta', { name: 'twitter:description', content: ogDescription }],
    ['meta', { name: 'twitter:image', content: `${siteUrl}og-image.jpg` }],
  ],

  themeConfig: {
    logo: '/logo.png',
    siteTitle: 'Testrium',

    nav: [
      { text: 'Home', link: '/' },
      { text: 'Guide', link: '/guide/' },
      { text: 'Features', link: '/features/' },
      { text: 'Configuration', link: '/configuration/' },
      { text: 'API', link: '/api/' },
      {
        text: `v${version}`,
        items: [
          { text: 'Changelog', link: 'https://github.com/testrium/testrium/blob/master/CHANGELOG.md' },
          { text: 'Releases', link: 'https://github.com/testrium/testrium/releases' },
          { text: 'License', link: '/legal/license' },
          { text: 'Trademark & Attribution', link: '/legal/trademark' },
          { text: 'Privacy Policy', link: '/legal/privacy' },
        ]
      }
    ],

    sidebar: {
      '/guide/': [
        {
          text: 'Getting Started',
          items: [
            { text: 'Introduction', link: '/guide/' },
            { text: 'Docker Setup', link: '/guide/docker-setup' },
            { text: 'Local Development', link: '/guide/local-dev' },
            { text: 'Coming from TestRail', link: '/guide/testrail-alternative' },
          ]
        }
      ],
      '/features/': [
        {
          text: 'Features',
          items: [
            { text: 'Overview', link: '/features/' },
            { text: 'Test Case Management', link: '/features/test-cases' },
            { text: 'Test Run Execution', link: '/features/test-runs' },
            { text: 'Bulk Operations', link: '/features/bulk-operations' },
            { text: 'JIRA Integration', link: '/features/jira-integration' },
            { text: 'Test Data Management', link: '/features/test-data' },
            { text: 'Reports & Analytics', link: '/features/reports' },
            { text: 'Notifications', link: '/features/notifications' },
            { text: 'Roles & Permissions', link: '/features/roles' },
          ]
        }
      ],
      '/configuration/': [
        {
          text: 'Configuration',
          items: [
            { text: 'Environment Variables', link: '/configuration/' },
          ]
        }
      ],
      '/api/': [
        {
          text: 'Automation API',
          items: [
            { text: 'Overview', link: '/api/' },
          ]
        }
      ],
      '/legal/': [
        {
          text: 'Legal',
          items: [
            { text: 'License', link: '/legal/license' },
            { text: 'Trademark & Attribution', link: '/legal/trademark' },
            { text: 'Privacy Policy', link: '/legal/privacy' },
          ]
        }
      ]
    },

    socialLinks: [
      { icon: 'github', link: 'https://github.com/testrium/testrium' },
      { icon: 'docker', link: 'https://hub.docker.com/r/sddmhossain/testrium' }
    ],

    footer: {
      message: 'Released under the <a href="/testrium/legal/license">Apache 2.0 License</a>. · <a href="/testrium/legal/privacy">Privacy Policy</a>',
      copyright: 'Copyright © 2025-present Mohammad Saddam Hossain and the Testrium contributors'
    },

    editLink: {
      pattern: 'https://github.com/testrium/testrium/edit/master/docs/:path',
      text: 'Edit this page on GitHub'
    },

    search: {
      provider: 'local'
    }
  }
})
